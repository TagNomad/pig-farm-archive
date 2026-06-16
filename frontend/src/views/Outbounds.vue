<template>
  <div class="page-grid">
    <FeatureHero
      title="出栏管理"
      description="记录出栏日期、类型、重量、销售单价和目的地，同步更新个体状态与圈舍存栏。"
      :image="visuals.outbound"
    />
  <section class="surface">
    <div class="toolbar">
      <div class="filters">
        <el-input v-model="query.earTag" placeholder="耳标号" clearable @keyup.enter="load" />
        <el-select v-model="query.outboundType" placeholder="出栏类型" clearable>
          <el-option label="销售" value="销售" />
          <el-option label="屠宰" value="屠宰" />
        </el-select>
        <el-button :icon="Search" @click="load">查询</el-button>
      </div>
      <el-button type="primary" :icon="Plus" @click="openDialog">新增出栏</el-button>
    </div>
    <el-table v-loading="loading" :data="rows" stripe>
      <el-table-column prop="earTag" label="耳标号" width="150" />
      <el-table-column prop="outboundDate" label="出栏日期" width="120" />
      <el-table-column prop="outboundType" label="类型" width="90" />
      <el-table-column prop="weight" label="重量(kg)" width="110" />
      <el-table-column prop="salePrice" label="单价" width="100" />
      <el-table-column prop="income" label="收入" width="120" />
      <el-table-column prop="destination" label="目的地" min-width="170" show-overflow-tooltip />
      <el-table-column prop="operator" label="经办人" width="120" />
      <el-table-column label="操作" width="90" fixed="right"><template #default="{ row }"><el-button link type="danger" @click="remove(row)">删除</el-button></template></el-table-column>
    </el-table>
    <el-pagination v-model:current-page="query.page" v-model:page-size="query.size" layout="total, prev, pager, next, sizes" :total="total" style="margin-top: 16px; justify-content: flex-end" @change="load" />
  </section>
  </div>

  <el-dialog v-model="dialogVisible" title="新增出栏记录" width="650px">
    <el-form :model="form" label-width="92px">
      <div class="form-grid">
        <el-form-item label="生猪个体">
          <el-select v-model="form.pigId" filterable style="width: 100%">
            <el-option v-for="pig in activePigs" :key="pig.id" :label="`${pig.earTag} / ${pig.currentPenName}`" :value="pig.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="出栏日期"><el-date-picker v-model="form.outboundDate" value-format="YYYY-MM-DD" type="date" style="width: 100%" /></el-form-item>
        <el-form-item label="出栏类型">
          <el-select v-model="form.outboundType" style="width: 100%">
            <el-option label="销售" value="销售" />
            <el-option label="屠宰" value="屠宰" />
          </el-select>
        </el-form-item>
        <el-form-item label="重量(kg)"><el-input-number v-model="form.weight" :min="0" :precision="2" style="width: 100%" /></el-form-item>
        <el-form-item label="销售单价"><el-input-number v-model="form.salePrice" :min="0" :precision="2" style="width: 100%" /></el-form-item>
        <el-form-item label="经办人"><el-input v-model="form.operator" /></el-form-item>
        <el-form-item class="full" label="目的地"><el-input v-model="form.destination" /></el-form-item>
      </div>
    </el-form>
    <template #footer><div class="dialog-footer"><el-button @click="dialogVisible = false">取消</el-button><el-button type="primary" :loading="saving" @click="save">保存</el-button></div></template>
  </el-dialog>
</template>

<script setup>
import { computed, onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus, Search } from '@element-plus/icons-vue'
import { outboundApi, pigApi } from '../api/modules'
import FeatureHero from '../components/FeatureHero.vue'
import { visuals } from '../assets/visuals'

const loading = ref(false)
const saving = ref(false)
const dialogVisible = ref(false)
const rows = ref([])
const pigs = ref([])
const total = ref(0)
const query = reactive({ earTag: '', outboundType: '', page: 1, size: 10 })
const form = reactive({})
const activePigs = computed(() => pigs.value.filter((pig) => pig.status === '在养'))

function today() {
  return new Date().toISOString().slice(0, 10)
}

async function loadRefs() {
  const data = await pigApi.list({ page: 1, size: 100, status: '在养' })
  pigs.value = data.records || []
}

async function load() {
  loading.value = true
  try {
    const data = await outboundApi.list(query)
    rows.value = data.records || []
    total.value = data.total || 0
  } finally {
    loading.value = false
  }
}

function openDialog() {
  Object.assign(form, { pigId: activePigs.value[0]?.id, outboundDate: today(), outboundType: '销售', weight: 0, salePrice: 0, destination: '', operator: '' })
  dialogVisible.value = true
}

async function save() {
  saving.value = true
  try {
    await outboundApi.create(form)
    ElMessage.success('出栏记录已保存')
    dialogVisible.value = false
    await loadRefs()
    load()
  } finally {
    saving.value = false
  }
}

async function remove(row) {
  await ElMessageBox.confirm(`确认删除 ${row.earTag} 的出栏记录？`, '删除确认', { type: 'warning' })
  await outboundApi.remove(row.id)
  ElMessage.success('删除成功')
  load()
}

onMounted(async () => {
  await loadRefs()
  load()
})
</script>
