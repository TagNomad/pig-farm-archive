<template>
  <div class="page-grid">
    <FeatureHero
      title="日常事件记录"
      description="记录免疫、转群、治疗、称重和饲喂调整等关键操作，形成可追溯的个体养殖过程档案。"
      :image="visuals.events"
    />
  <section class="surface">
    <el-tabs v-model="activeTab" @tab-change="load">
      <el-tab-pane label="免疫记录" name="immunization">
        <div class="tab-visual">
          <img :src="visuals.immunization" alt="免疫记录" />
          <div><strong>免疫事件</strong><span>记录疫苗、剂量、日期、执行人和投入成本。</span></div>
        </div>
        <div class="toolbar">
          <div class="filters">
            <el-input v-model="immuneQuery.earTag" placeholder="耳标号" clearable @keyup.enter="loadImmunizations" />
            <el-button :icon="Search" @click="loadImmunizations">查询</el-button>
          </div>
          <el-button type="primary" :icon="Plus" @click="openImmuneDialog">新增免疫</el-button>
        </div>
        <el-table v-loading="loading" :data="immuneRows" stripe>
          <el-table-column prop="earTag" label="耳标号" width="150" />
          <el-table-column prop="vaccineName" label="疫苗名称" min-width="170" />
          <el-table-column prop="eventDate" label="免疫日期" width="120" />
          <el-table-column prop="dose" label="剂量" width="100" />
          <el-table-column prop="operator" label="执行人" width="120" />
          <el-table-column prop="cost" label="成本" width="100" />
          <el-table-column prop="remark" label="备注" min-width="160" show-overflow-tooltip />
          <el-table-column label="操作" width="90" fixed="right"><template #default="{ row }"><el-button link type="danger" @click="removeImmune(row)">删除</el-button></template></el-table-column>
        </el-table>
        <el-pagination v-model:current-page="immuneQuery.page" v-model:page-size="immuneQuery.size" layout="total, prev, pager, next, sizes" :total="immuneTotal" style="margin-top: 16px; justify-content: flex-end" @change="loadImmunizations" />
      </el-tab-pane>

      <el-tab-pane label="转群记录" name="transfer">
        <div class="tab-visual">
          <img :src="visuals.transfer" alt="转群记录" />
          <div><strong>转群事件</strong><span>通过事务保护圈舍存栏和个体位置同步更新。</span></div>
        </div>
        <div class="toolbar">
          <div class="filters">
            <el-input v-model="transferQuery.earTag" placeholder="耳标号" clearable @keyup.enter="loadTransfers" />
            <el-button :icon="Search" @click="loadTransfers">查询</el-button>
          </div>
          <el-button type="primary" :icon="Plus" @click="openTransferDialog">新增转群</el-button>
        </div>
        <el-table v-loading="loading" :data="transferRows" stripe>
          <el-table-column prop="earTag" label="耳标号" width="150" />
          <el-table-column prop="sourcePenName" label="原圈舍" width="140" />
          <el-table-column prop="targetPenName" label="目标圈舍" width="140" />
          <el-table-column prop="transferDate" label="转群日期" width="120" />
          <el-table-column prop="reason" label="原因" min-width="200" show-overflow-tooltip />
          <el-table-column prop="operator" label="执行人" width="120" />
          <el-table-column label="操作" width="90" fixed="right"><template #default="{ row }"><el-button link type="danger" @click="removeTransfer(row)">删除</el-button></template></el-table-column>
        </el-table>
        <el-pagination v-model:current-page="transferQuery.page" v-model:page-size="transferQuery.size" layout="total, prev, pager, next, sizes" :total="transferTotal" style="margin-top: 16px; justify-content: flex-end" @change="loadTransfers" />
      </el-tab-pane>

      <el-tab-pane label="其他事件" name="other">
        <div class="tab-visual">
          <img :src="visuals.events" alt="其他事件" />
          <div><strong>其他事件</strong><span>覆盖治疗、称重、饲喂调整等日常作业记录。</span></div>
        </div>
        <div class="toolbar">
          <div class="filters">
            <el-input v-model="otherQuery.earTag" placeholder="耳标号" clearable @keyup.enter="loadOthers" />
            <el-select v-model="otherQuery.eventType" placeholder="事件类型" clearable>
              <el-option label="治疗" value="治疗" />
              <el-option label="称重" value="称重" />
              <el-option label="饲喂调整" value="饲喂调整" />
            </el-select>
            <el-button :icon="Search" @click="loadOthers">查询</el-button>
          </div>
          <el-button type="primary" :icon="Plus" @click="openOtherDialog">新增事件</el-button>
        </div>
        <el-table v-loading="loading" :data="otherRows" stripe>
          <el-table-column prop="earTag" label="耳标号" width="150" />
          <el-table-column prop="eventType" label="类型" width="110" />
          <el-table-column prop="eventDate" label="日期" width="120" />
          <el-table-column prop="detail" label="详细信息" min-width="260" show-overflow-tooltip />
          <el-table-column prop="operator" label="执行人" width="120" />
          <el-table-column prop="cost" label="成本" width="100" />
          <el-table-column label="操作" width="90" fixed="right"><template #default="{ row }"><el-button link type="danger" @click="removeOther(row)">删除</el-button></template></el-table-column>
        </el-table>
        <el-pagination v-model:current-page="otherQuery.page" v-model:page-size="otherQuery.size" layout="total, prev, pager, next, sizes" :total="otherTotal" style="margin-top: 16px; justify-content: flex-end" @change="loadOthers" />
      </el-tab-pane>
    </el-tabs>
  </section>
  </div>

  <el-dialog v-model="immuneDialog" title="新增免疫记录" width="620px">
    <el-form :model="immuneForm" label-width="92px">
      <div class="form-grid">
        <el-form-item label="生猪个体"><pig-select v-model="immuneForm.pigId" :pigs="pigs" /></el-form-item>
        <el-form-item label="疫苗">
          <el-select v-model="immuneForm.catalogItemId" style="width: 100%" @change="syncVaccine">
            <el-option v-for="item in vaccineItems" :key="item.id" :label="item.name" :value="item.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="免疫日期"><el-date-picker v-model="immuneForm.eventDate" value-format="YYYY-MM-DD" type="date" style="width: 100%" /></el-form-item>
        <el-form-item label="剂量"><el-input v-model="immuneForm.dose" /></el-form-item>
        <el-form-item label="执行人"><el-input v-model="immuneForm.operator" /></el-form-item>
        <el-form-item label="成本"><el-input-number v-model="immuneForm.cost" :min="0" :precision="2" style="width: 100%" /></el-form-item>
        <el-form-item class="full" label="备注"><el-input v-model="immuneForm.remark" type="textarea" :rows="3" /></el-form-item>
      </div>
    </el-form>
    <template #footer><div class="dialog-footer"><el-button @click="immuneDialog = false">取消</el-button><el-button type="primary" :loading="saving" @click="saveImmune">保存</el-button></div></template>
  </el-dialog>

  <el-dialog v-model="transferDialog" title="新增转群记录" width="620px">
    <el-form :model="transferForm" label-width="92px">
      <div class="form-grid">
        <el-form-item label="生猪个体"><pig-select v-model="transferForm.pigId" :pigs="activePigs" /></el-form-item>
        <el-form-item label="目标圈舍">
          <el-select v-model="transferForm.targetPenId" style="width: 100%">
            <el-option v-for="pen in pens" :key="pen.id" :label="`${pen.name} (${pen.currentCount}/${pen.capacity})`" :value="pen.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="转群日期"><el-date-picker v-model="transferForm.transferDate" value-format="YYYY-MM-DD" type="date" style="width: 100%" /></el-form-item>
        <el-form-item label="执行人"><el-input v-model="transferForm.operator" /></el-form-item>
        <el-form-item class="full" label="原因"><el-input v-model="transferForm.reason" type="textarea" :rows="3" /></el-form-item>
      </div>
    </el-form>
    <template #footer><div class="dialog-footer"><el-button @click="transferDialog = false">取消</el-button><el-button type="primary" :loading="saving" @click="saveTransfer">保存</el-button></div></template>
  </el-dialog>

  <el-dialog v-model="otherDialog" title="新增其他事件" width="620px">
    <el-form :model="otherForm" label-width="92px">
      <div class="form-grid">
        <el-form-item label="生猪个体"><pig-select v-model="otherForm.pigId" :pigs="pigs" /></el-form-item>
        <el-form-item label="事件类型">
          <el-select v-model="otherForm.eventType" style="width: 100%">
            <el-option label="治疗" value="治疗" />
            <el-option label="称重" value="称重" />
            <el-option label="饲喂调整" value="饲喂调整" />
          </el-select>
        </el-form-item>
        <el-form-item label="事件日期"><el-date-picker v-model="otherForm.eventDate" value-format="YYYY-MM-DD" type="date" style="width: 100%" /></el-form-item>
        <el-form-item label="执行人"><el-input v-model="otherForm.operator" /></el-form-item>
        <el-form-item label="成本"><el-input-number v-model="otherForm.cost" :min="0" :precision="2" style="width: 100%" /></el-form-item>
        <el-form-item class="full" label="详细信息"><el-input v-model="otherForm.detail" type="textarea" :rows="3" /></el-form-item>
      </div>
    </el-form>
    <template #footer><div class="dialog-footer"><el-button @click="otherDialog = false">取消</el-button><el-button type="primary" :loading="saving" @click="saveOther">保存</el-button></div></template>
  </el-dialog>
</template>

<script setup>
import { computed, defineComponent, h, onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox, ElOption, ElSelect } from 'element-plus'
import { Plus, Search } from '@element-plus/icons-vue'
import { eventApi, itemApi, penApi, pigApi } from '../api/modules'
import FeatureHero from '../components/FeatureHero.vue'
import { visuals } from '../assets/visuals'

const PigSelect = defineComponent({
  props: { modelValue: Number, pigs: Array },
  emits: ['update:modelValue'],
  setup(props, { emit }) {
    return () => h(ElSelect, {
      modelValue: props.modelValue,
      'onUpdate:modelValue': (value) => emit('update:modelValue', value),
      style: 'width: 100%',
      filterable: true,
      placeholder: '选择耳标'
    }, () => (props.pigs || []).map((pig) => h(ElOption, {
      key: pig.id,
      label: `${pig.earTag} / ${pig.currentPenName || '-'}`,
      value: pig.id
    })))
  }
})

const activeTab = ref('immunization')
const loading = ref(false)
const saving = ref(false)
const immuneDialog = ref(false)
const transferDialog = ref(false)
const otherDialog = ref(false)
const pigs = ref([])
const pens = ref([])
const items = ref([])
const immuneRows = ref([])
const transferRows = ref([])
const otherRows = ref([])
const immuneTotal = ref(0)
const transferTotal = ref(0)
const otherTotal = ref(0)
const immuneQuery = reactive({ earTag: '', page: 1, size: 10 })
const transferQuery = reactive({ earTag: '', page: 1, size: 10 })
const otherQuery = reactive({ earTag: '', eventType: '', page: 1, size: 10 })
const immuneForm = reactive({})
const transferForm = reactive({})
const otherForm = reactive({})
const vaccineItems = computed(() => items.value.filter((item) => item.itemType === '疫苗'))
const activePigs = computed(() => pigs.value.filter((pig) => pig.status === '在养'))

function today() {
  return new Date().toISOString().slice(0, 10)
}

async function loadRefs() {
  const [pigData, penData, itemData] = await Promise.all([
    pigApi.list({ page: 1, size: 100 }),
    penApi.list({ page: 1, size: 100 }),
    itemApi.list({ page: 1, size: 100 })
  ])
  pigs.value = pigData.records || []
  pens.value = penData.records || []
  items.value = itemData.records || []
}

async function load() {
  if (activeTab.value === 'immunization') return loadImmunizations()
  if (activeTab.value === 'transfer') return loadTransfers()
  return loadOthers()
}

async function loadImmunizations() {
  loading.value = true
  try {
    const data = await eventApi.immunizations(immuneQuery)
    immuneRows.value = data.records || []
    immuneTotal.value = data.total || 0
  } finally {
    loading.value = false
  }
}

async function loadTransfers() {
  loading.value = true
  try {
    const data = await eventApi.transfers(transferQuery)
    transferRows.value = data.records || []
    transferTotal.value = data.total || 0
  } finally {
    loading.value = false
  }
}

async function loadOthers() {
  loading.value = true
  try {
    const data = await eventApi.others(otherQuery)
    otherRows.value = data.records || []
    otherTotal.value = data.total || 0
  } finally {
    loading.value = false
  }
}

function openImmuneDialog() {
  Object.assign(immuneForm, { pigId: activePigs.value[0]?.id, catalogItemId: vaccineItems.value[0]?.id, vaccineName: vaccineItems.value[0]?.name || '', eventDate: today(), dose: '', operator: '', cost: vaccineItems.value[0]?.unitPrice || 0, remark: '' })
  immuneDialog.value = true
}

function syncVaccine(id) {
  const item = items.value.find((entry) => entry.id === id)
  immuneForm.vaccineName = item?.name || ''
  immuneForm.cost = Number(item?.unitPrice || 0)
}

async function saveImmune() {
  saving.value = true
  try {
    await eventApi.createImmunization(immuneForm)
    ElMessage.success('免疫记录已保存')
    immuneDialog.value = false
    loadImmunizations()
  } finally {
    saving.value = false
  }
}

function openTransferDialog() {
  Object.assign(transferForm, { pigId: activePigs.value[0]?.id, targetPenId: pens.value[0]?.id, transferDate: today(), reason: '', operator: '' })
  transferDialog.value = true
}

async function saveTransfer() {
  saving.value = true
  try {
    await eventApi.createTransfer(transferForm)
    ElMessage.success('转群完成')
    transferDialog.value = false
    await loadRefs()
    loadTransfers()
  } finally {
    saving.value = false
  }
}

function openOtherDialog() {
  Object.assign(otherForm, { pigId: pigs.value[0]?.id, eventType: '治疗', eventDate: today(), detail: '', operator: '', cost: 0 })
  otherDialog.value = true
}

async function saveOther() {
  saving.value = true
  try {
    await eventApi.createOther(otherForm)
    ElMessage.success('事件已保存')
    otherDialog.value = false
    loadOthers()
  } finally {
    saving.value = false
  }
}

async function removeImmune(row) {
  await ElMessageBox.confirm(`确认删除 ${row.earTag} 的免疫记录？`, '删除确认', { type: 'warning' })
  await eventApi.removeImmunization(row.id)
  ElMessage.success('删除成功')
  loadImmunizations()
}

async function removeTransfer(row) {
  await ElMessageBox.confirm(`确认删除 ${row.earTag} 的转群记录？`, '删除确认', { type: 'warning' })
  await eventApi.removeTransfer(row.id)
  ElMessage.success('删除成功')
  loadTransfers()
}

async function removeOther(row) {
  await ElMessageBox.confirm(`确认删除 ${row.earTag} 的事件记录？`, '删除确认', { type: 'warning' })
  await eventApi.removeOther(row.id)
  ElMessage.success('删除成功')
  loadOthers()
}

onMounted(async () => {
  await loadRefs()
  load()
})
</script>
