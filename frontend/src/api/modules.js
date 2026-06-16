import http from './http'

export const authApi = {
  login: (data) => http.post('/api/auth/login', data),
  me: () => http.get('/api/auth/me')
}

export const dashboardApi = {
  stats: () => http.get('/api/reports/dashboard')
}

export const penApi = {
  list: (params) => http.get('/api/pens', { params }),
  create: (data) => http.post('/api/pens', data),
  update: (id, data) => http.put(`/api/pens/${id}`, data),
  remove: (id) => http.delete(`/api/pens/${id}`)
}

export const itemApi = {
  list: (params) => http.get('/api/items', { params }),
  create: (data) => http.post('/api/items', data),
  update: (id, data) => http.put(`/api/items/${id}`, data),
  remove: (id) => http.delete(`/api/items/${id}`)
}

export const batchApi = {
  list: (params) => http.get('/api/batches', { params }),
  create: (data) => http.post('/api/batches', data),
  update: (id, data) => http.put(`/api/batches/${id}`, data),
  remove: (id) => http.delete(`/api/batches/${id}`)
}

export const pigApi = {
  list: (params) => http.get('/api/pigs', { params }),
  create: (data) => http.post('/api/pigs', data),
  update: (id, data) => http.put(`/api/pigs/${id}`, data),
  remove: (id) => http.delete(`/api/pigs/${id}`)
}

export const eventApi = {
  immunizations: (params) => http.get('/api/events/immunizations', { params }),
  createImmunization: (data) => http.post('/api/events/immunizations', data),
  removeImmunization: (id) => http.delete(`/api/events/immunizations/${id}`),
  transfers: (params) => http.get('/api/events/transfers', { params }),
  createTransfer: (data) => http.post('/api/events/transfers', data),
  removeTransfer: (id) => http.delete(`/api/events/transfers/${id}`),
  others: (params) => http.get('/api/events/others', { params }),
  createOther: (data) => http.post('/api/events/others', data),
  removeOther: (id) => http.delete(`/api/events/others/${id}`)
}

export const outboundApi = {
  list: (params) => http.get('/api/outbounds', { params }),
  create: (data) => http.post('/api/outbounds', data),
  remove: (id) => http.delete(`/api/outbounds/${id}`)
}

export const reportApi = {
  outboundCost: (params) => http.get('/api/reports/outbound-cost', { params })
}
