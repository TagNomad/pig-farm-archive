<template>
  <div class="page-grid">
    <FeatureHero
      title="圈舍管理"
      description="建立圈舍编号、类型、容量和负责人档案，让存栏变化、可用状态和转群承载能力都有明确依据。"
      :image="visuals.pens"
    />
  <section class="surface">
    <div class="toolbar">
      <div class="filters">
        <el-input v-model="query.keyword" placeholder="编号/名称/负责人" clearable @keyup.enter="load" />
        <el-select v-model="query.type" placeholder="圈舍类型" clearable>
          <el-option v-for="type in penTypes" :key="type" :label="type" :value="type" />
        </el-select>
        <el-select v-model="query.status" placeholder="状态" clearable>
          <el-option label="正常" value="NORMAL" />
          <el-option label="停用" value="DISABLED" />
        </el-select>
        <el-button :icon="Search" @click="load">查询</el-button>
      </div>
      <el-button type="primary" :icon="Plus" @click="openDialog()">新增圈舍</el-button>
    </div>
    <el-table v-loading="loading" :data="rows" stripe>
      <el-table-column prop="code" label="圈舍编号" width="130" />
      <el-table-column prop="name" label="名称" min-width="150" />
      <el-table-column prop="type" label="类型" width="110" />
      <el-table-column label="存栏/容量" width="120">
        <template #default="{ row }">{{ row.currentCount }} / {{ row.capacity }}</template>
      </el-table-column>
      <el-table-column prop="manager" label="负责人" width="110" />
      <el-table-column label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="row.status === 'NORMAL' ? 'success' : 'info'" effect="plain">
            {{ row.status === 'NORMAL' ? '正常' : '停用' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="remark" label="备注" min-width="160" show-overflow-tooltip />
      <el-table-column label="操作" width="170" fixed="right">
        <template #default="{ row }">
          <el-button link type="primary" @click="openDialog(row)">编辑</el-button>
          <el-button link type="danger" @click="remove(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination
      v-model:current-page="query.page"
      v-model:page-size="query.size"
      layout="total, prev, pager, next, sizes"
      :total="total"
      style="margin-top: 16px; justify-content: flex-end"
      @change="load"
    />
  </section>
  </div>

  <el-dialog v-model="dialogVisible" :title="form.id ? '编辑圈舍' : '新增圈舍'" width="620px">
    <el-form :model="form" label-width="92px">
      <div class="form-grid">
        <el-form-item label="圈舍编号"><el-input v-model="form.code" /></el-form-item>
        <el-form-item label="名称"><el-input v-model="form.name" /></el-form-item>
        <el-form-item label="类型">
          <el-select v-model="form.type" style="width: 100%">
            <el-option v-for="type in penTypes" :key="type" :label="type" :value="type" />
          </el-select>
        </el-form-item>
        <el-form-item label="容量"><el-input-number v-model="form.capacity" :min="1" style="width: 100%" /></el-form-item>
        <el-form-item label="当前存栏"><el-input-number v-model="form.currentCount" :min="0" style="width: 100%" /></el-form-item>
        <el-form-item label="负责人"><el-input v-model="form.manager" /></el-form-item>
        <el-form-item label="状态">
          <el-select v-model="form.status" style="width: 100%">
            <el-option label="正常" value="NORMAL" />
            <el-option label="停用" value="DISABLED" />
          </el-select>
        </el-form-item>
        <el-form-item class="full" label="备注"><el-input v-model="form.remark" type="textarea" :rows="3" /></el-form-item>
      </div>
    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="saving" @click="save">保存</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus, Search } from '@element-plus/icons-vue'
import { penApi } from '../api/modules'
import FeatureHero from '../components/FeatureHero.vue'
import { visuals } from '../assets/visuals'

const penTypes = ['配种舍', '妊娠舍', '分娩舍', '育肥舍', '隔离舍']
const loading = ref(false)
const saving = ref(false)
const dialogVisible = ref(false)
const rows = ref([])
const total = ref(0)
const query = reactive({ keyword: '', type: '', status: '', page: 1, size: 10 })
const form = reactive({})

async function load() {
  loading.value = true
  try {
    const data = await penApi.list(query)
    rows.value = data.records || []
    total.value = data.total || 0
  } finally {
    loading.value = false
  }
}

function openDialog(row) {
  Object.assign(form, row || { code: '', name: '', type: '育肥舍', capacity: 100, currentCount: 0, manager: '', status: 'NORMAL', remark: '' })
  dialogVisible.value = true
}

async function save() {
  saving.value = true
  try {
    if (form.id) await penApi.update(form.id, form)
    else await penApi.create(form)
    ElMessage.success('保存成功')
    dialogVisible.value = false
    load()
  } finally {
    saving.value = false
  }
}

async function remove(row) {
  await ElMessageBox.confirm(`确认删除圈舍 ${row.name}？`, '删除确认', { type: 'warning' })
  await penApi.remove(row.id)
  ElMessage.success('删除成功')
  load()
}

onMounted(load)
</script>
