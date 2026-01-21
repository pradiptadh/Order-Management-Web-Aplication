<template>
  <div id="app">
    <router-view />
  </div>
</template>

<script setup>
import { onMounted } from 'vue'

onMounted(() => {
  document.title = 'Order Management'
})
</script>

<style>
#app {
  min-height: 100vh;
}
</style>
