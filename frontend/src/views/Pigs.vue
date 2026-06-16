<template>
  <div class="page-grid">
    <FeatureHero
      title="生猪个体档案"
      description="以电子耳标为核心建立唯一档案，集中管理性别、品种、血统、批次、当前圈舍和生命周期状态。"
      :image="visuals.pigs"
    />
  <section class="surface">
    <div class="toolbar">
      <div class="filters">
        <el-input v-model="query.earTag" placeholder="耳标号" clearable @keyup.enter="load" />
        <el-select v-model="query.batchId" placeholder="所属批次" clearable>
          <el-option v-for="batch in batches" :key="batch.id" :label="batch.batchNo" :value="batch.id" />
        </el-select>
        <el-select v-model="query.penId" placeholder="当前圈舍" clearable>
          <el-option v-for="pen in pens" :key="pen.id" :label="pen.name" :value="pen.id" />
        </el-select>
        <el-select v-model="query.status" placeholder="状态" clearable>
          <el-option label="在养" value="在养" />
          <el-option label="已出栏" value="已出栏" />
          <el-option label="死亡" value="死亡" />
        </el-select>
        <el-button :icon="Search" @click="load">查询</el-button>
      </div>
      <el-button type="primary" :icon="Plus" @click="openDialog()">新增档案</el-button>
    </div>
    <el-table v-loading="loading" :data="rows" stripe>
      <el-table-column prop="earTag" label="耳标号" width="150" />
      <el-table-column prop="gender" label="性别" width="70" />
      <el-table-column prop="birthDate" label="出生/入栏日期" width="140" />
      <el-table-column prop="breed" label="品种" width="110" />
      <el-table-column prop="batchNo" label="所属批次" width="140" />
      <el-table-column prop="currentPenName" label="当前圈舍" width="140" />
      <el-table-column label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="statusType(row.status)" effect="plain">{{ row.status }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="血统" min-width="150">
        <template #default="{ row }">{{ row.fatherLine || '-' }} / {{ row.motherLine || '-' }}</template>
      </el-table-column>
      <el-table-column label="操作" width="170" fixed="right">
        <template #default="{ row }">
          <el-button link type="primary" @click="openDialog(row)">编辑</el-button>
          <el-button link type="danger" @click="remove(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination v-model:current-page="query.page" v-model:page-size="query.size" layout="total, prev, pager, next, sizes" :total="total" style="margin-top: 16px; justify-content: flex-end" @change="load" />
  </section>
  </div>

  <el-dialog v-model="dialogVisible" :title="form.id ? '编辑生猪档案' : '新增生猪档案'" width="760px">
    <el-form :model="form" label-width="112px">
      <div class="form-grid">
        <el-form-item label="耳标号"><el-input v-model="form.earTag" /></el-form-item>
        <el-form-item label="性别">
          <el-select v-model="form.gender" style="width: 100%">
            <el-option label="公" value="公" />
            <el-option label="母" value="母" />
          </el-select>
        </el-form-item>
        <el-form-item label="出生/入栏日期"><el-date-picker v-model="form.birthDate" value-format="YYYY-MM-DD" type="date" style="width: 100%" /></el-form-item>
        <el-form-item label="品种"><el-input v-model="form.breed" /></el-form-item>
        <el-form-item label="父系"><el-input v-model="form.fatherLine" /></el-form-item>
        <el-form-item label="母系"><el-input v-model="form.motherLine" /></el-form-item>
        <el-form-item label="所属批次">
          <el-select v-model="form.batchId" style="width: 100%">
            <el-option v-for="batch in batches" :key="batch.id" :label="batch.batchNo" :value="batch.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="当前圈舍">
          <el-select v-model="form.currentPenId" style="width: 100%">
            <el-option v-for="pen in pens" :key="pen.id" :label="`${pen.name} (${pen.currentCount}/${pen.capacity})`" :value="pen.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="form.status" style="width: 100%">
            <el-option label="在养" value="在养" />
            <el-option label="已出栏" value="已出栏" />
            <el-option label="死亡" value="死亡" />
          </el-select>
        </el-form-item>
      </div>
    </el-form>
    <template #footer><div class="dialog-footer"><el-button @click="dialogVisible = false">取消</el-button><el-button type="primary" :loading="saving" @click="save">保存</el-button></div></template>
  </el-dialog>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus, Search } from '@element-plus/icons-vue'
import { batchApi, penApi, pigApi } from '../api/modules'
import FeatureHero from '../components/FeatureHero.vue'
import { visuals } from '../assets/visuals'

const loading = ref(false)
const saving = ref(false)
const dialogVisible = ref(false)
const rows = ref([])
const pens = ref([])
const batches = ref([])
const total = ref(0)
const query = reactive({ earTag: '', batchId: '', penId: '', status: '', page: 1, size: 10 })
const form = reactive({})

function statusType(status) {
  if (status === '在养') return 'success'
  if (status === '已出栏') return 'warning'
  return 'danger'
}

async function loadRefs() {
  const [penData, batchData] = await Promise.all([
    penApi.list({ page: 1, size: 100 }),
    batchApi.list({ page: 1, size: 100 })
  ])
  pens.value = penData.records || []
  batches.value = batchData.records || []
}

async function load() {
  loading.value = true
  try {
    const data = await pigApi.list(query)
    rows.value = data.records || []
    total.value = data.total || 0
  } finally {
    loading.value = false
  }
}

function openDialog(row) {
  Object.assign(form, row || {
    earTag: '',
    gender: '公',
    birthDate: '',
    breed: '',
    fatherLine: '',
    motherLine: '',
    batchId: batches.value[0]?.id,
    currentPenId: pens.value[0]?.id,
    status: '在养'
  })
  dialogVisible.value = true
}

async function save() {
  saving.value = true
  try {
    if (form.id) await pigApi.update(form.id, form)
    else await pigApi.create(form)
    ElMessage.success('保存成功')
    dialogVisible.value = false
    await loadRefs()
    load()
  } finally {
    saving.value = false
  }
}

async function remove(row) {
  await ElMessageBox.confirm(`确认删除耳标 ${row.earTag}？`, '删除确认', { type: 'warning' })
  await pigApi.remove(row.id)
  ElMessage.success('删除成功')
  await loadRefs()
  load()
}

onMounted(async () => {
  await loadRefs()
  load()
})
</script>
