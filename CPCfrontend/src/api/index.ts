import axios from 'axios'

const api = axios.create({
  baseURL: 'http://localhost:8081',
  timeout: 5000
})

api.interceptors.response.use(
  response => response.data,
  error => Promise.reject(error)
)

export default api

export const getRegions = () => api.get('/api/regions/list')
export const getGpuResources = (params: any) => api.get('/api/gpu/list', { params })
export const getGpuModelsByRegion = (regionId: number) => api.get('/api/gpu/models', { params: { regionId } })
export const login = (data: any) => api.post('/api/auth/login', data)
export const register = (data: any) => api.post('/api/auth/register', data)
