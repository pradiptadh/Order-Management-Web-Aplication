<template>
  <div class="modal-overlay" @click.self="$emit('close')">
    <div class="modal" v-if="order">
      <div class="modal-header">
        <h2>Order Details #{{ order.id }}</h2>
        <button @click="$emit('close')" class="close-btn">&times;</button>
      </div>

      <div class="modal-body">
        <div v-if="loading" class="loading">Loading...</div>

        <div v-else-if="error" class="error">{{ error }}</div>

        <div v-else class="order-details">
          <div class="detail-row">
            <span class="label">ID:</span>
            <span class="value">{{ order.id }}</span>
          </div>

          <div class="detail-row">
            <span class="label">Customer Name:</span>
            <span class="value">{{ order.customerName }}</span>
          </div>

          <div class="detail-row">
            <span class="label">Item Name:</span>
            <span class="value">{{ order.itemName }}</span>
          </div>

          <div class="detail-row">
            <span class="label">Amount:</span>
            <span class="value">{{ formatAmount(order.amount) }}</span>
          </div>

          <div class="detail-row">
            <span class="label">Status:</span>
            <span :class="['value', 'status', order.status.toLowerCase()]">
              {{ order.status }}
            </span>
          </div>

          <div class="detail-row">
            <span class="label">Created At:</span>
            <span class="value">{{ formatDate(order.createdAt) }}</span>
          </div>

          <div class="detail-row">
            <span class="label">Updated At:</span>
            <span class="value">{{ formatDate(order.updatedAt) }}</span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import api from '../services/api.js'

const props = defineProps({
  orderId: {
    type: Number,
    required: true
  }
})

const emit = defineEmits(['close'])

const order = ref(null)
const loading = ref(false)
const error = ref(null)

const fetchOrder = async () => {
  loading.value = true
  error.value = null
  try {
    const response = await api.getOrder(props.orderId)
    order.value = response.data.data
  } catch (err) {
    error.value = 'Failed to fetch order: ' + (err.response?.data?.message || err.message)
  } finally {
    loading.value = false
  }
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

onMounted(() => {
  fetchOrder()
})
</script>

<style scoped>
.modal-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.5);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 1000;
}

.modal {
  background: white;
  border-radius: 8px;
  width: 90%;
  max-width: 500px;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
}

.modal-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px;
  border-bottom: 1px solid #ddd;
}

.modal-header h2 {
  margin: 0;
  color: #333;
}

.close-btn {
  background: none;
  border: none;
  font-size: 24px;
  cursor: pointer;
  color: #999;
  padding: 0;
  width: 32px;
  height: 32px;
}

.close-btn:hover {
  color: #333;
}

.modal-body {
  padding: 20px;
}

.order-details {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.detail-row {
  display: flex;
  justify-content: space-between;
  padding: 12px;
  background: #f8f9fa;
  border-radius: 4px;
}

.detail-row .label {
  font-weight: 600;
  color: #333;
}

.detail-row .value {
  color: #555;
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

.loading {
  text-align: center;
  padding: 40px;
  color: #666;
}

.error {
  background: #f8d7da;
  color: #721c24;
  padding: 12px;
  border-radius: 4px;
}
</style>
