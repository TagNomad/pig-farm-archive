<template>
  <div class="page-grid">
    <FeatureHero
      title="出栏与成本统计"
      description="按批次或时间范围关联生猪档案、出栏记录和事件成本，输出收入、投入和预估利润。"
      :image="visuals.reports"
    />
    <section class="surface">
      <div class="toolbar">
        <div class="filters">
          <el-input v-model="query.batchNo" placeholder="批次号" clearable @keyup.enter="load" />
          <el-date-picker v-model="query.startDate" value-format="YYYY-MM-DD" type="date" placeholder="开始日期" />
          <el-date-picker v-model="query.endDate" value-format="YYYY-MM-DD" type="date" placeholder="结束日期" />
          <el-button :icon="Search" @click="load">统计</el-button>
        </div>
      </div>
      <section class="metric-grid" style="margin-bottom: 16px">
        <div class="metric"><span>出栏头数</span><strong>{{ report.outboundCount || 0 }}</strong><small>筛选范围内合计</small></div>
        <div class="metric"><span>总重量</span><strong>{{ number(report.totalWeight) }}</strong><small>单位 kg</small></div>
        <div class="metric"><span>总收入</span><strong>¥{{ number(report.totalIncome) }}</strong><small>销售单价计算</small></div>
        <div class="metric"><span>预估利润</span><strong>¥{{ number(report.estimatedProfit) }}</strong><small>收入 - 投入成本</small></div>
      </section>
      <div ref="chartRef" class="chart"></div>
    </section>
    <section class="surface">
      <el-table v-loading="loading" :data="report.rows || []" stripe>
        <el-table-column prop="batchNo" label="批次号" width="150" />
        <el-table-column prop="outboundCount" label="出栏头数" width="100" />
        <el-table-column prop="totalWeight" label="总重量(kg)" width="130" />
        <el-table-column prop="totalIncome" label="总收入" width="130" />
        <el-table-column prop="vaccineCost" label="疫苗成本" width="120" />
        <el-table-column prop="otherCost" label="其他成本" width="120" />
        <el-table-column prop="totalCost" label="总成本" width="120" />
        <el-table-column prop="estimatedProfit" label="预估利润" min-width="130" />
      </el-table>
    </section>
  </div>
</template>

<script setup>
import { nextTick, onMounted, onUnmounted, reactive, ref } from 'vue'
import * as echarts from 'echarts'
import { Search } from '@element-plus/icons-vue'
import { reportApi } from '../api/modules'
import FeatureHero from '../components/FeatureHero.vue'
import { visuals } from '../assets/visuals'

const loading = ref(false)
const chartRef = ref(null)
const query = reactive({ batchNo: '', startDate: '', endDate: '' })
const report = reactive({ rows: [] })
let chart

function number(value) {
  return Number(value || 0).toFixed(2)
}

async function load() {
  loading.value = true
  try {
    const data = await reportApi.outboundCost(query)
    Object.assign(report, data || { rows: [] })
    await nextTick()
    draw()
  } finally {
    loading.value = false
  }
}

function draw() {
  if (!chartRef.value) return
  const rows = report.rows || []
  chart = chart || echarts.init(chartRef.value)
  chart.setOption({
    tooltip: { trigger: 'axis' },
    legend: { top: 0 },
    grid: { left: 48, right: 24, top: 42, bottom: 36 },
    xAxis: { type: 'category', data: rows.map((row) => row.batchNo) },
    yAxis: { type: 'value' },
    series: [
      { name: '收入', type: 'bar', data: rows.map((row) => Number(row.totalIncome || 0)), itemStyle: { color: '#2f6f9f' } },
      { name: '成本', type: 'bar', data: rows.map((row) => Number(row.totalCost || 0)), itemStyle: { color: '#bd7a16' } },
      { name: '利润', type: 'line', smooth: true, data: rows.map((row) => Number(row.estimatedProfit || 0)), itemStyle: { color: '#1f8a70' } }
    ]
  })
}

function resize() {
  chart?.resize()
}

onMounted(() => {
  load()
  window.addEventListener('resize', resize)
})

onUnmounted(() => {
  window.removeEventListener('resize', resize)
  chart?.dispose()
})
</script>
