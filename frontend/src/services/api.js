import axios from 'axios'

const api = axios.create({
  baseURL: 'http://localhost:8089/api',
  headers: {
    'Content-Type': 'application/json'
  }
})

export default {
  getOrders(page = 0, size = 10) {
    return api.get(`/orders?page=${page}&size=${size}&sort=createdAt,desc`)
  },

  getOrder(id) {
    return api.get(`/orders/${id}`)
  },

  createOrder(data) {
    return api.post('/orders', data)
  },

  updateOrder(id, data) {
    return api.put(`/orders/${id}`, data)
  },

  cancelOrder(id) {
    return api.delete(`/orders/${id}`)
  }
}
