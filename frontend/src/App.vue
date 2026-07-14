<script setup>
import { ref, onMounted } from 'vue'

const apiUrl = import.meta.env.VITE_API_URL || 'http://localhost:8089'
const backendMessage = ref('loading...')
const testdbRows = ref([])
const testdbError = ref('')

onMounted(async () => {
  try {
    const res = await fetch(apiUrl + '/')
    backendMessage.value = await res.text()
  } catch (e) {
    backendMessage.value = 'could not reach backend'
  }

  try {
    const res = await fetch(apiUrl + '/api/testdb')
    testdbRows.value = await res.json()
  } catch (e) {
    testdbError.value = 'could not load testdb rows'
  }
})
</script>

<template>
  <h1>Hello World from frontend</h1>
  <p>Backend : {{ backendMessage }}</p>

  <h2>testdb rows</h2>
  <p v-if="testdbError">{{ testdbError }}</p>
  <table v-else>
    <tbody>
      <tr v-for="row in testdbRows" :key="row.id">
        <td>{{ row.id }}</td>
        <td>{{ row.name }}</td>
        <td>{{ row.code }}</td>
      </tr>
    </tbody>
  </table>
</template>
