# Order Management Frontend

Vue.js 3 frontend for Order Management API.

## Prerequisites

- Node.js 16+ installed
- Backend API running on http://localhost:8089

## Setup

```bash
cd frontend

# Install dependencies
npm install

# Run development server
npm run dev
```

**Note:** If you encounter SSL/certificate errors, try:
```bash
npm config set strict-ssl false
npm install
```

The app will be available at http://localhost:5173

## Features

- View all orders with pagination
- Create new order
- Update existing order
- View order details
- Cancel order
- Responsive design

## Tech Stack

- Vue 3 (Composition API)
- Vue Router
- Axios
- Vite

## Project Structure

```
src/
├── components/
│   ├── OrderForm.vue      # Create/Edit form
│   └── OrderDetail.vue    # Detail modal
├── views/
│   └── OrderList.vue      # Main list page
├── services/
│   └── api.js             # API service
├── router/
│   └── index.js           # Router config
├── App.vue
└── main.js
```
