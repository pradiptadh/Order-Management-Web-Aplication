import { createRouter, createWebHistory } from 'vue-router'
import OrderList from '../views/OrderList.vue'

const routes = [
  {
    path: '/',
    name: 'orders',
    component: OrderList
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
