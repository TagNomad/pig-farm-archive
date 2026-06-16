import { createRouter, createWebHistory } from 'vue-router'
import { authState, hasRole } from '../stores/auth'
import AppLayout from '../components/AppLayout.vue'

const routes = [
  { path: '/login', name: 'login', component: () => import('../views/Login.vue') },
  {
    path: '/',
    component: AppLayout,
    redirect: '/dashboard',
    children: [
      { path: 'dashboard', name: 'dashboard', component: () => import('../views/Dashboard.vue') },
      { path: 'pens', name: 'pens', component: () => import('../views/Pens.vue') },
      { path: 'items', name: 'items', component: () => import('../views/Items.vue'), meta: { roles: ['ADMIN', 'BREEDING_MANAGER', 'FEEDER'] } },
      { path: 'batches', name: 'batches', component: () => import('../views/Batches.vue') },
      { path: 'pigs', name: 'pigs', component: () => import('../views/Pigs.vue') },
      { path: 'events', name: 'events', component: () => import('../views/Events.vue') },
      { path: 'outbounds', name: 'outbounds', component: () => import('../views/Outbounds.vue'), meta: { roles: ['ADMIN', 'BREEDING_MANAGER', 'FARM_MANAGER'] } },
      { path: 'reports', name: 'reports', component: () => import('../views/Reports.vue'), meta: { roles: ['ADMIN', 'FARM_MANAGER'] } }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to) => {
  if (to.path !== '/login' && !authState.token) {
    return '/login'
  }
  if (to.meta.roles && !hasRole(to.meta.roles)) {
    return '/dashboard'
  }
  if (to.path === '/login' && authState.token) {
    return '/dashboard'
  }
  return true
})

export default router
