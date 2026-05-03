import api from './axiosInstance'

export const getProducts = (page = 0, size = 10) =>
  api.get(`/v1/products?page=${page}&size=${size}`)

export const getProduct = (id) => api.get(`/v1/products/${id}`)

export const searchProducts = (query) =>
  api.get(`/v1/products/search?q=${query}`)

export const createProduct = (data) => api.post('/v1/products', data)

export const updateProduct = (id, data) =>
  api.put(`/v1/products/update/${id}`, data)

export const deleteProduct = (id) => api.delete(`/v1/products/${id}`)

export const getRecommendations = (productId, category, limit = 5) =>
  api.post('/v1/products/recommendations', { productId, category, limit })
