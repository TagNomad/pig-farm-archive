<template>
  <el-container class="app-shell">
    <el-aside width="248px" class="sidebar">
      <div class="brand">
        <div class="brand-mark">猪</div>
        <div>
          <strong>生猪养殖档案</strong>
          <span>Archive Console</span>
        </div>
      </div>
      <el-menu :default-active="$route.path" router class="nav-menu">
        <el-menu-item v-for="item in visibleMenus" :key="item.path" :index="item.path">
          <el-icon><component :is="item.icon" /></el-icon>
          <span>{{ item.label }}</span>
        </el-menu-item>
      </el-menu>
    </el-aside>
    <el-container>
      <el-header class="topbar">
        <div>
          <div class="page-title">{{ currentTitle }}</div>
          <div class="page-subtitle">圈舍、档案、事件、出栏与成本一体化管理</div>
        </div>
        <div class="top-actions">
          <el-tag type="info" effect="plain">{{ roleName }}</el-tag>
          <el-dropdown>
            <button class="user-button">
              <el-icon><User /></el-icon>
              <span>{{ authState.user?.realName || authState.user?.username }}</span>
            </button>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item @click="logout">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </el-header>
      <el-main class="main-panel">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { authState, clearAuth, hasRole } from '../stores/auth'

const route = useRoute()
const router = useRouter()

const menus = [
  { path: '/dashboard', label: '经营仪表盘', icon: 'DataAnalysis' },
  { path: '/pens', label: '圈舍管理', icon: 'House' },
  { path: '/items', label: '疫苗药品字典', icon: 'FirstAidKit', roles: ['ADMIN', 'BREEDING_MANAGER', 'FEEDER'] },
  { path: '/batches', label: '批次管理', icon: 'Collection' },
  { path: '/pigs', label: '生猪档案', icon: 'Tickets' },
  { path: '/events', label: '日常事件', icon: 'Calendar' },
  { path: '/outbounds', label: '出栏管理', icon: 'Van', roles: ['ADMIN', 'BREEDING_MANAGER', 'FARM_MANAGER'] },
  { path: '/reports', label: '成本统计', icon: 'TrendCharts', roles: ['ADMIN', 'FARM_MANAGER'] }
]

const roleMap = {
  ADMIN: '系统管理员',
  BREEDING_MANAGER: '养殖管理员',
  FEEDER: '饲养员',
  FARM_MANAGER: '场长/财务'
}

const visibleMenus = computed(() => menus.filter((item) => hasRole(item.roles)))
const currentTitle = computed(() => menus.find((item) => item.path === route.path)?.label || '工作台')
const roleName = computed(() => roleMap[authState.user?.role] || '登录用户')

function logout() {
  clearAuth()
  router.push('/login')
}
</script>
