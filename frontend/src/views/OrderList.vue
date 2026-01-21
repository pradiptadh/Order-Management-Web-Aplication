<template>
  <div class="order-list">
    <div class="header">
      <h1>Order Management</h1>
      <button @click="showCreateForm = true" class="btn btn-primary">
        + New Order
      </button>
    </div>

    <div v-if="loading" class="loading">Loading...</div>

    <div v-else-if="error" class="error">{{ error }}</div>

    <div v-else class="table-container">
      <table class="table">
        <thead>
          <tr>
            <th>No</th>
            <th>Customer</th>
            <th>Item</th>
            <th>Amount</th>
            <th>Status</th>
            <th>Created At</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="(order, index) in orders" :key="order.id">
            <td>{{ pagination.page * pagination.size + index + 1 }}</td>
            <td>{{ order.customerName }}</td>
            <td>{{ order.itemName }}</td>
            <td>{{ formatAmount(order.amount) }}</td>
            <td>
              <span :class="['status', order.status.toLowerCase()]">
                {{ order.status }}
              </span>
            </td>
            <td>{{ formatDate(order.createdAt) }}</td>
            <td class="actions">
              <button @click="viewOrder(order.id)" class="btn-sm btn-view">
                View
              </button>
              <button
                v-if="order.status !== 'CANCELLED'"
                @click="editOrder(order)"
                class="btn-sm btn-edit"
              >
                Edit
              </button>
              <button
                v-if="order.status !== 'CANCELLED'"
                @click="cancelOrder(order.id)"
                class="btn-sm btn-cancel"
              >
                Cancel
              </button>
            </td>
          </tr>
        </tbody>
      </table>

      <div v-if="pagination.totalElements > 0" class="pagination">
        <button
          :disabled="pagination.page === 0"
          @click="changePage(pagination.page - 1)"
          class="btn-sm"
        >
          Previous
        </button>

        <template v-for="pageNum in displayedPages" :key="pageNum">
          <span v-if="pageNum === '...'" class="pagination-ellipsis">...</span>
          <button
            v-else
            :class="['btn-sm', 'page-number', { active: pageNum === pagination.page }]"
            @click="changePage(pageNum)"
          >
            {{ pageNum + 1 }}
          </button>
        </template>

        <button
          :disabled="pagination.page >= pagination.totalPages - 1"
          @click="changePage(pagination.page + 1)"
          class="btn-sm"
        >
          Next
        </button>

        <span class="pagination-info">
          {{ pagination.totalElements }} total
        </span>
      </div>
    </div>

    <OrderForm
      v-if="showCreateForm || editingOrder"
      :order="editingOrder"
      @save="handleSave"
      @close="handleCloseForm"
    />

    <OrderDetail
      v-if="viewingOrder"
      :order-id="viewingOrder"
      @close="viewingOrder = null"
    />
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import api from '../services/api.js'
import OrderForm from '../components/OrderForm.vue'
import OrderDetail from '../components/OrderDetail.vue'

const orders = ref([])
const loading = ref(false)
const error = ref(null)
const showCreateForm = ref(false)
const editingOrder = ref(null)
const viewingOrder = ref(null)
const pagination = ref({
  page: 0,
  size: 5,
  totalPages: 0,
  totalElements: 0
})

const fetchOrders = async (page = 0) => {
  loading.value = true
  error.value = null
  try {
    const response = await api.getOrders(page, pagination.value.size)
    orders.value = response.data.data.content
    pagination.value = {
      page: response.data.data.page,
      size: response.data.data.size,
      totalPages: response.data.data.totalPages,
      totalElements: response.data.data.totalElements
    }
  } catch (err) {
    error.value = 'Failed to fetch orders: ' + (err.response?.data?.message || err.message)
  } finally {
    loading.value = false
  }
}

// Generate page numbers with ellipsis
const displayedPages = computed(() => {
  const totalPages = pagination.value.totalPages
  const currentPage = pagination.value.page

  if (totalPages <= 7) {
    // Show all pages if 7 or less
    return Array.from({ length: totalPages }, (_, i) => i)
  }

  // Always show first page
  if (currentPage <= 3) {
    return [0, 1, 2, 3, 4, '...', totalPages - 1]
  }

  // Always show last page
  if (currentPage >= totalPages - 4) {
    return [0, '...', totalPages - 5, totalPages - 4, totalPages - 3, totalPages - 2, totalPages - 1]
  }

  // Show pages around current page
  return [0, '...', currentPage - 1, currentPage, currentPage + 1, '...', totalPages - 1]
})

const changePage = (page) => {
  fetchOrders(page)
}

const formatAmount = (amount) => {
  return new Intl.NumberFormat('en-US', {
    style: 'currency',
    currency: 'USD'
  }).format(amount)
}

const formatDate = (dateString) => {
  return new Date(dateString).toLocaleString()
}

const viewOrder = (id) => {
  viewingOrder.value = id
}

const editOrder = (order) => {
  editingOrder.value = { ...order }
}

const cancelOrder = async (id) => {
  if (!confirm('Are you sure you want to cancel this order?')) return

  try {
    await api.cancelOrder(id)
    await fetchOrders(pagination.value.page)
  } catch (err) {
    alert('Failed to cancel order: ' + (err.response?.data?.message || err.message))
  }
}

const handleSave = async () => {
  handleCloseForm()
  await fetchOrders(pagination.value.page)
}

const handleCloseForm = () => {
  showCreateForm.value = false
  editingOrder.value = null
}

onMounted(() => {
  fetchOrders()
})
</script>

<style scoped>
.order-list {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.header h1 {
  color: #333;
}

.table-container {
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
  overflow: hidden;
}

.table {
  width: 100%;
  border-collapse: collapse;
}

.table th,
.table td {
  padding: 12px;
  text-align: left;
  border-bottom: 1px solid #ddd;
}

.table th {
  background: #f8f9fa;
  font-weight: 600;
  color: #333;
}

.table tbody tr:hover {
  background: #f5f5f5;
}

.status {
  padding: 4px 12px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 600;
  text-transform: uppercase;
}

.status.created {
  background: #d4edda;
  color: #155724;
}

.status.updated {
  background: #cce5ff;
  color: #004085;
}

.status.cancelled {
  background: #f8d7da;
  color: #721c24;
}

.actions {
  display: flex;
  gap: 8px;
}

.btn {
  padding: 10px 20px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
  font-weight: 500;
  transition: all 0.2s;
}

.btn-primary {
  background: #007bff;
  color: white;
}

.btn-primary:hover {
  background: #0056b3;
}

.btn-sm {
  padding: 6px 12px;
  font-size: 12px;
  border: 1px solid #ddd;
  background: white;
  border-radius: 4px;
  cursor: pointer;
}

.btn-view:hover {
  background: #007bff;
  color: white;
  border-color: #007bff;
}

.btn-edit:hover {
  background: #ffc107;
  border-color: #ffc107;
}

.btn-cancel:hover {
  background: #dc3545;
  color: white;
  border-color: #dc3545;
}

.pagination {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 16px;
  padding: 16px;
  border-top: 1px solid #ddd;
}

.pagination button:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

.page-number {
  min-width: 36px;
  padding: 6px 12px;
  border: 1px solid #007bff;
  color: #007bff;
  background: white;
}

.page-number:hover {
  background: #007bff;
  color: white;
}

.page-number.active {
  background: #007bff;
  color: white;
}

.pagination-ellipsis {
  padding: 0 4px;
  color: #666;
}

.pagination-info {
  margin-left: 8px;
  color: #666;
  font-size: 14px;
}

.loading {
  text-align: center;
  padding: 40px;
  color: #666;
}

.error {
  background: #f8d7da;
  color: #721c24;
  padding: 16px;
  border-radius: 4px;
  margin-bottom: 20px;
}
</style>
