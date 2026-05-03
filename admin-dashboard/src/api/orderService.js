import api from './axiosInstance'

export const getOrders = () => api.get('/v1/orders')

export const getOrder = (id) => api.get(`/v1/order/${id}`)

export const updateOrderStatus = (id, status) =>
  api.patch(`/v1/order/update/status/${id}`, { status })
