<template>
  <div class="page-grid">
    <FeatureHero
      title="经营仪表盘"
      description="用一屏掌握在养规模、出栏进度、圈舍基础配置和近30天经营表现，帮助场长快速判断当前养殖运行状态。"
      :image="visuals.dashboard"
    />
    <section class="metric-grid">
      <div class="metric">
        <span>在养生猪</span>
        <strong>{{ stats.activePigs || 0 }}</strong>
        <small>当前可管理个体数量</small>
      </div>
      <div class="metric">
        <span>已出栏</span>
        <strong>{{ stats.outboundPigs || 0 }}</strong>
        <small>累计出栏档案数量</small>
      </div>
      <div class="metric">
        <span>圈舍数量</span>
        <strong>{{ stats.penCount || 0 }}</strong>
        <small>已建档圈舍单元</small>
      </div>
      <div class="metric">
        <span>近30天预估利润</span>
        <strong>¥{{ money(stats.monthProfit) }}</strong>
        <small>收入扣除免疫和事件成本</small>
      </div>
    </section>
    <FeatureGallery />
    <section class="surface">
      <div class="toolbar">
        <div>
          <h3 style="margin: 0">经营概览</h3>
          <p style="margin: 6px 0 0; color: var(--muted)">近30天收入与利润状态</p>
        </div>
        <el-button :icon="Refresh" @click="load">刷新</el-button>
      </div>
      <div ref="chartRef" class="chart"></div>
    </section>
  </div>
</template>

<script setup>
import { onMounted, onUnmounted, reactive, ref } from 'vue'
import * as echarts from 'echarts'
import { Refresh } from '@element-plus/icons-vue'
import { dashboardApi } from '../api/modules'
import FeatureHero from '../components/FeatureHero.vue'
import FeatureGallery from '../components/FeatureGallery.vue'
import { visuals } from '../assets/visuals'

const stats = reactive({})
const chartRef = ref(null)
let chart

function money(value) {
  return Number(value || 0).toFixed(2)
}

async function load() {
  const data = await dashboardApi.stats()
  Object.assign(stats, data || {})
  draw()
}

function draw() {
  if (!chartRef.value) return
  chart = chart || echarts.init(chartRef.value)
  chart.setOption({
    tooltip: { trigger: 'axis' },
    grid: { left: 44, right: 24, top: 34, bottom: 36 },
    xAxis: { type: 'category', data: ['近30天收入', '近30天利润'] },
    yAxis: { type: 'value' },
    series: [{
      type: 'bar',
      barWidth: 42,
      data: [
        { value: Number(stats.monthIncome || 0), itemStyle: { color: '#2f6f9f' } },
        { value: Number(stats.monthProfit || 0), itemStyle: { color: '#1f8a70' } }
      ]
    }]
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
