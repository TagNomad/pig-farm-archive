import { reactive } from 'vue'

const savedUser = localStorage.getItem('pigfarm_user')

export const authState = reactive({
  token: localStorage.getItem('pigfarm_token') || '',
  user: savedUser ? JSON.parse(savedUser) : null
})

export function setAuth(token, user) {
  authState.token = token
  authState.user = user
  localStorage.setItem('pigfarm_token', token)
  localStorage.setItem('pigfarm_user', JSON.stringify(user))
}

export function clearAuth() {
  authState.token = ''
  authState.user = null
  localStorage.removeItem('pigfarm_token')
  localStorage.removeItem('pigfarm_user')
}

export function hasRole(roles) {
  if (!roles || roles.length === 0) return true
  return authState.user && roles.includes(authState.user.role)
}
