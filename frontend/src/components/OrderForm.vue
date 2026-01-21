<template>
  <div class="modal-overlay" @click.self="$emit('close')">
    <div class="modal">
      <div class="modal-header">
        <h2>{{ isEdit ? 'Edit Order' : 'Create New Order' }}</h2>
        <button @click="$emit('close')" class="close-btn">&times;</button>
      </div>

      <form @submit.prevent="handleSubmit" class="modal-body">
        <div class="form-group">
          <label for="customerName">Customer Name *</label>
          <input
            id="customerName"
            v-model="formData.customerName"
            type="text"
            required
            placeholder="Enter customer name"
          />
        </div>

        <div class="form-group">
          <label for="itemName">Item Name *</label>
          <input
            id="itemName"
            v-model="formData.itemName"
            type="text"
            required
            placeholder="Enter item name"
          />
        </div>

        <div class="form-group">
          <label for="amount">Amount *</label>
          <input
            id="amount"
            v-model.number="formData.amount"
            type="number"
            step="0.01"
            min="0.01"
            required
            placeholder="Enter amount"
          />
        </div>

        <div v-if="error" class="error">{{ error }}</div>

        <div class="modal-footer">
          <button type="button" @click="$emit('close')" class="btn btn-secondary">
            Cancel
          </button>
          <button type="submit" class="btn btn-primary" :disabled="loading">
            {{ loading ? 'Saving...' : (isEdit ? 'Update' : 'Create') }}
          </button>
        </div>
      </form>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, watch } from 'vue'
import api from '../services/api.js'

const props = defineProps({
  order: {
    type: Object,
    default: null
  }
})

const emit = defineEmits(['save', 'close'])

const formData = reactive({
  customerName: '',
  itemName: '',
  amount: ''
})

const loading = ref(false)
const error = ref(null)

const isEdit = computed(() => !!props.order)

watch(() => props.order, (newOrder) => {
  if (newOrder) {
    formData.customerName = newOrder.customerName || ''
    formData.itemName = newOrder.itemName || ''
    formData.amount = newOrder.amount || ''
  } else {
    formData.customerName = ''
    formData.itemName = ''
    formData.amount = ''
  }
}, { immediate: true })

const handleSubmit = async () => {
  error.value = null
  loading.value = true

  try {
    if (props.order) {
      await api.updateOrder(props.order.id, formData)
    } else {
      await api.createOrder(formData)
    }
    emit('save')
  } catch (err) {
    error.value = err.response?.data?.message || 'Failed to save order'
  } finally {
    loading.value = false
  }
}
</script>

<script>
import { computed } from 'vue'
export default {
  computed
}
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

.form-group {
  margin-bottom: 16px;
}

.form-group label {
  display: block;
  margin-bottom: 6px;
  color: #333;
  font-weight: 500;
}

.form-group input {
  width: 100%;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
}

.form-group input:focus {
  outline: none;
  border-color: #007bff;
  box-shadow: 0 0 0 3px rgba(0, 123, 255, 0.1);
}

.modal-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
  margin-top: 20px;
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

.btn-primary:hover:not(:disabled) {
  background: #0056b3;
}

.btn-primary:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.btn-secondary {
  background: #6c757d;
  color: white;
}

.btn-secondary:hover {
  background: #545b62;
}

.error {
  background: #f8d7da;
  color: #721c24;
  padding: 12px;
  border-radius: 4px;
  margin-bottom: 16px;
}
</style>
