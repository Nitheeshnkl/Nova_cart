import api from './axiosInstance'

export const login = (username, password) =>
  api.post('/v1/auth/token', { username, password })

export const logout = () => api.post('/v1/auth/logout')

export const getCurrentUser = () => api.get('/v1/auth/me')
