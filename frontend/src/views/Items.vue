<template>
  <div class="page-grid">
    <FeatureHero
      title="疫苗药品字典"
      description="维护免疫和治疗所需的标准品目信息，包括规格、厂家、用法和预估单价，为成本统计提供统一口径。"
      :image="visuals.catalog"
    />
  <section class="surface">
    <div class="toolbar">
      <div class="filters">
        <el-input v-model="query.keyword" placeholder="品目/厂家" clearable @keyup.enter="load" />
        <el-select v-model="query.itemType" placeholder="品目类型" clearable>
          <el-option label="疫苗" value="疫苗" />
          <el-option label="药品" value="药品" />
        </el-select>
        <el-button :icon="Search" @click="load">查询</el-button>
      </div>
      <el-button type="primary" :icon="Plus" @click="openDialog()">新增品目</el-button>
    </div>
    <el-table v-loading="loading" :data="rows" stripe>
      <el-table-column prop="itemType" label="类型" width="90" />
      <el-table-column prop="name" label="名称" min-width="160" />
      <el-table-column prop="specification" label="规格" width="130" />
      <el-table-column prop="manufacturer" label="生产厂家" min-width="140" />
      <el-table-column prop="usageMethod" label="使用方法" min-width="200" show-overflow-tooltip />
      <el-table-column prop="unitPrice" label="单价" width="100" />
      <el-table-column label="状态" width="90">
        <template #default="{ row }"><el-tag :type="row.enabled ? 'success' : 'info'" effect="plain">{{ row.enabled ? '启用' : '停用' }}</el-tag></template>
      </el-table-column>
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

  <el-dialog v-model="dialogVisible" :title="form.id ? '编辑品目' : '新增品目'" width="650px">
    <el-form :model="form" label-width="92px">
      <div class="form-grid">
        <el-form-item label="类型">
          <el-select v-model="form.itemType" style="width: 100%">
            <el-option label="疫苗" value="疫苗" />
            <el-option label="药品" value="药品" />
          </el-select>
        </el-form-item>
        <el-form-item label="名称"><el-input v-model="form.name" /></el-form-item>
        <el-form-item label="规格"><el-input v-model="form.specification" /></el-form-item>
        <el-form-item label="生产厂家"><el-input v-model="form.manufacturer" /></el-form-item>
        <el-form-item label="单价"><el-input-number v-model="form.unitPrice" :min="0" :precision="2" style="width: 100%" /></el-form-item>
        <el-form-item label="状态"><el-switch v-model="form.enabled" active-text="启用" inactive-text="停用" /></el-form-item>
        <el-form-item class="full" label="使用方法"><el-input v-model="form.usageMethod" type="textarea" :rows="3" /></el-form-item>
      </div>
    </el-form>
    <template #footer><div class="dialog-footer"><el-button @click="dialogVisible = false">取消</el-button><el-button type="primary" :loading="saving" @click="save">保存</el-button></div></template>
  </el-dialog>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus, Search } from '@element-plus/icons-vue'
import { itemApi } from '../api/modules'
import FeatureHero from '../components/FeatureHero.vue'
import { visuals } from '../assets/visuals'

const loading = ref(false)
const saving = ref(false)
const dialogVisible = ref(false)
const rows = ref([])
const total = ref(0)
const query = reactive({ keyword: '', itemType: '', page: 1, size: 10 })
const form = reactive({})

async function load() {
  loading.value = true
  try {
    const data = await itemApi.list(query)
    rows.value = data.records || []
    total.value = data.total || 0
  } finally {
    loading.value = false
  }
}

function openDialog(row) {
  Object.assign(form, row || { itemType: '疫苗', name: '', specification: '', manufacturer: '', usageMethod: '', unitPrice: 0, enabled: true })
  dialogVisible.value = true
}

async function save() {
  saving.value = true
  try {
    if (form.id) await itemApi.update(form.id, form)
    else await itemApi.create(form)
    ElMessage.success('保存成功')
    dialogVisible.value = false
    load()
  } finally {
    saving.value = false
  }
}

async function remove(row) {
  await ElMessageBox.confirm(`确认删除 ${row.name}？`, '删除确认', { type: 'warning' })
  await itemApi.remove(row.id)
  ElMessage.success('删除成功')
  load()
}

onMounted(load)
</script>
