<script setup>
import { onMounted, ref } from 'vue'

const products = ref([])
const error = ref(null)

onMounted(async () => {
  try {
    const response = await fetch('http://localhost:8080/api/products')
    if (!response.ok) throw new Error(`Request failed: ${response.status}`)
    products.value = await response.json()
  } catch (err) {
    error.value = err.message
  }
})
</script>

<template>
  <div class="product-list">
    <p v-if="error" class="error">Failed to load products: {{ error }}</p>

    <div v-else class="grid">
      <article v-for="product in products" :key="product.id" class="card">
        <img :src="product.imageUrl" :alt="product.name" />
        <h3>{{ product.name }}</h3>
        <p class="brand">{{ product.brand }} · {{ product.category }}</p>
        <p class="price">${{ product.price }}</p>
      </article>
    </div>
  </div>
</template>

<style scoped>
.grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  gap: 1.5rem;
}

.card {
  border: 1px solid #ddd;
  border-radius: 8px;
  padding: 1rem;
  text-align: center;
}

.card img {
  width: 100%;
  height: auto;
  border-radius: 4px;
}

.brand {
  text-transform: capitalize;
  color: #666;
  font-size: 0.9rem;
}

.price {
  font-weight: bold;
}

.error {
  color: #c00;
}
</style>
