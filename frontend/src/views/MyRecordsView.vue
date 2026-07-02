<template>
  <div class="page">
    <h2>我的借閱紀錄</h2>
 
    <p v-if="message" :class="messageType">{{ message }}</p>
 
    <p v-if="isLoading">載入中...</p>
 
    <table v-else>
      <thead>
        <tr>
          <th>書名</th>
          <th>狀態</th>
          <th>借閱時間</th>
          <th>歸還時間</th>
          <th></th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="record in records" :key="record.recordId">
          <td>{{ record.bookName }}</td>
          <td>{{ record.inventoryStatus }}</td>
          <td>{{ formatDate(record.borrowingTime) }}</td>
          <td>{{ record.returnTime ? formatDate(record.returnTime) : '尚未歸還' }}</td>
          <td>
            <!-- returnTime 為 null 代表這本書還沒還，才顯示還書按鈕 -->
            <button
              v-if="!record.returnTime"
              @click="handleReturn(record.inventoryId)"
              :disabled="returningId === record.inventoryId"
            >
              {{ returningId === record.inventoryId ? '歸還中...' : '歸還' }}
            </button>
          </td>
        </tr>
      </tbody>
    </table>
 
    <p v-if="!isLoading && records.length === 0">目前沒有任何借閱紀錄</p>
  </div>
</template>
 
<script setup>
import { ref, onMounted } from 'vue'
import apiClient from '../api/axios'
 
const records = ref([])
const isLoading = ref(true)
const message = ref('')
const messageType = ref('')
const returningId = ref(null)
 
async function fetchMyRecords() {
  isLoading.value = true
  try {
    const response = await apiClient.get('/borrowing/my-records')
    records.value = response.data
  } catch (error) {
    message.value = '借閱紀錄載入失敗'
    messageType.value = 'error'
  } finally {
    isLoading.value = false
  }
}
 
async function handleReturn(inventoryId) {
  message.value = ''
  returningId.value = inventoryId
 
  try {
    const response = await apiClient.post('/borrowing/return', { inventoryId })
    message.value = `還書成功！（${response.data.message}）`
    messageType.value = 'success'
 
    //還書成功後，重新抓一次最新的借閱紀錄，讓畫面即時更新狀態
    await fetchMyRecords()
 
  } catch (error) {
    if (error.response && error.response.data && error.response.data.message) {
      message.value = error.response.data.message
    } else {
      message.value = '還書失敗，請稍後再試'
    }
    messageType.value = 'error'
  } finally {
    returningId.value = null
  }
}
 
function formatDate(dateTimeString) {
  if (!dateTimeString) return ''
  const date = new Date(dateTimeString)
  return date.toLocaleString('zh-TW')
}
 
onMounted(() => {
  fetchMyRecords()
})
</script>
 
<style scoped>
table {
  width: 100%;
  border-collapse: collapse;
  margin-top: 16px;
}
 
th, td {
  text-align: left;
  padding: 8px;
  border-bottom: 1px solid #ddd;
}
 
button {
  padding: 6px 14px;
  cursor: pointer;
}
 
button:disabled {
  cursor: not-allowed;
  opacity: 0.6;
}
 
.success {
  color: #2e7d32;
}
 
.error {
  color: #d32f2f;
}
</style>