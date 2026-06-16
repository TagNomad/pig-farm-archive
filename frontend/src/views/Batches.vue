<template>
  <div class="page-grid">
    <FeatureHero
      title="批次管理"
      description="按入栏或出生批次组织猪群，记录品种、来源和初始圈舍，支撑后续档案追踪与批次级出栏统计。"
      :image="visuals.batches"
    />
  <section class="surface">
    <div class="toolbar">
      <div class="filters">
        <el-input v-model="query.batchNo" placeholder="批次号" clearable @keyup.enter="load" />
        <el-input v-model="query.breed" placeholder="品种" clearable @keyup.enter="load" />
        <el-select v-model="query.penId" placeholder="初始圈舍" clearable>
          <el-option v-for="pen in pens" :key="pen.id" :label="pen.name" :value="pen.id" />
        </el-select>
        <el-button :icon="Search" @click="load">查询</el-button>
      </div>
      <el-button type="primary" :icon="Plus" @click="openDialog()">新增批次</el-button>
    </div>
    <el-table v-loading="loading" :data="rows" stripe>
      <el-table-column prop="batchNo" label="批次号" width="150" />
      <el-table-column prop="entryDate" label="入栏/出生日期" width="140" />
      <el-table-column prop="breed" label="品种" width="120" />
      <el-table-column prop="source" label="来源" min-width="150" />
      <el-table-column prop="initialPenName" label="初始圈舍" width="140" />
      <el-table-column prop="remark" label="备注" min-width="180" show-overflow-tooltip />
      <el-table-column label="操作" width="160" fixed="right">
        <template #default="{ row }">
          <el-button link type="primary" @click="openDialog(row)">编辑</el-button>
          <el-button link type="danger" @click="remove(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination v-model:current-page="query.page" v-model:page-size="query.size" layout="total, prev, pager, next, sizes" :total="total" style="margin-top: 16px; justify-content: flex-end" @change="load" />
  </section>
  </div>

  <el-dialog v-model="dialogVisible" :title="form.id ? '编辑批次' : '新增批次'" width="650px">
    <el-form :model="form" label-width="110px">
      <div class="form-grid">
        <el-form-item label="批次号"><el-input v-model="form.batchNo" /></el-form-item>
        <el-form-item label="入栏/出生日期"><el-date-picker v-model="form.entryDate" value-format="YYYY-MM-DD" type="date" style="width: 100%" /></el-form-item>
        <el-form-item label="品种"><el-input v-model="form.breed" /></el-form-item>
        <el-form-item label="来源"><el-input v-model="form.source" /></el-form-item>
        <el-form-item label="初始圈舍">
          <el-select v-model="form.initialPenId" style="width: 100%">
            <el-option v-for="pen in pens" :key="pen.id" :label="pen.name" :value="pen.id" />
          </el-select>
        </el-form-item>
        <el-form-item class="full" label="备注"><el-input v-model="form.remark" type="textarea" :rows="3" /></el-form-item>
      </div>
    </el-form>
    <template #footer><div class="dialog-footer"><el-button @click="dialogVisible = false">取消</el-button><el-button type="primary" :loading="saving" @click="save">保存</el-button></div></template>
  </el-dialog>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus, Search } from '@element-plus/icons-vue'
import { batchApi, penApi } from '../api/modules'
import FeatureHero from '../components/FeatureHero.vue'
import { visuals } from '../assets/visuals'

const loading = ref(false)
const saving = ref(false)
const dialogVisible = ref(false)
const rows = ref([])
const pens = ref([])
const total = ref(0)
const query = reactive({ batchNo: '', breed: '', penId: '', page: 1, size: 10 })
const form = reactive({})

async function loadRefs() {
  const data = await penApi.list({ page: 1, size: 100 })
  pens.value = data.records || []
}

async function load() {
  loading.value = true
  try {
    const data = await batchApi.list(query)
    rows.value = data.records || []
    total.value = data.total || 0
  } finally {
    loading.value = false
  }
}

function openDialog(row) {
  Object.assign(form, row || { batchNo: '', entryDate: '', breed: '', source: '', initialPenId: pens.value[0]?.id, remark: '' })
  dialogVisible.value = true
}

async function save() {
  saving.value = true
  try {
    if (form.id) await batchApi.update(form.id, form)
    else await batchApi.create(form)
    ElMessage.success('保存成功')
    dialogVisible.value = false
    load()
  } finally {
    saving.value = false
  }
}

async function remove(row) {
  await ElMessageBox.confirm(`确认删除批次 ${row.batchNo}？`, '删除确认', { type: 'warning' })
  await batchApi.remove(row.id)
  ElMessage.success('删除成功')
  load()
}

onMounted(async () => {
  await loadRefs()
  load()
})
</script>
