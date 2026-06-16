import batches from './batches.png'
import catalog from './catalog.png'
import dashboard from './dashboard.png'
import events from './events.png'
import immunization from './immunization.png'
import loginHero from './login-hero.png'
import outbound from './outbound.png'
import pens from './pens.png'
import pigs from './pigs.png'
import reports from './reports.png'
import transfer from './transfer.png'

export const visuals = {
  batches,
  catalog,
  dashboard,
  events,
  immunization,
  loginHero,
  outbound,
  pens,
  pigs,
  reports,
  transfer
}

export const featureVisuals = [
  { title: '圈舍管理', caption: '容量、类型、负责人、存栏状态', image: pens, to: '/pens' },
  { title: '疫苗药品', caption: '免疫与治疗品目标准维护', image: catalog, to: '/items' },
  { title: '批次管理', caption: '入栏来源、品种和初始圈舍', image: batches, to: '/batches' },
  { title: '生猪档案', caption: '电子耳标与个体全周期追踪', image: pigs, to: '/pigs' },
  { title: '免疫记录', caption: '疫苗、剂量、日期和执行人', image: immunization, to: '/events' },
  { title: '转群记录', caption: '跨圈舍流转与事务一致性', image: transfer, to: '/events' },
  { title: '其他事件', caption: '治疗、称重、饲喂调整', image: events, to: '/events' },
  { title: '出栏管理', caption: '重量、单价、目的地与收入', image: outbound, to: '/outbounds' },
  { title: '成本统计', caption: '收入、投入成本和预估利润', image: reports, to: '/reports' }
]
