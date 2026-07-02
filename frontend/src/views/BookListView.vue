<template>
  <div class="page">
    <h2>書籍列表</h2>
 
    <p v-if="message" :class="messageType">{{ message }}</p>
 
    <p v-if="isLoading">載入中...</p>
 
    <table v-else>
      <thead>
        <tr>
          <th>書名</th>
          <th>作者</th>
          <th>簡介</th>
          <th></th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="book in books" :key="book.isbn">
          <td>{{ book.name }}</td>
          <td>{{ book.author }}</td>
          <td>{{ book.introduction }}</td>
          <td>
            <button
              v-if="book.available"
              @click="handleBorrow(book.isbn)"
              :disabled="borrowingIsbn === book.isbn"
            >
              {{ borrowingIsbn === book.isbn ? '借閱中...' : '借閱' }}
            </button>
            <button v-else disabled class="unavailable">
              出借中
            </button>
          </td>
        </tr>
      </tbody>
    </table>
 
    <p v-if="!isLoading && books.length === 0">目前沒有任何書籍資料</p>
  </div>
</template>
 
<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import apiClient from '../api/axios'
 
const router = useRouter()
 
const books = ref([])
const isLoading = ref(true)
const message = ref('')
const messageType = ref('') // 'success' 或 'error'
const borrowingIsbn = ref(null) //記錄目前正在借閱哪一本書，避免重複點擊
 
async function fetchBooks() {
  isLoading.value = true
  try {
    const response = await apiClient.get('/books')
    books.value = response.data
  } catch (error) {
    message.value = '書籍列表載入失敗'
    messageType.value = 'error'
  } finally {
    isLoading.value = false
  }
}
 
async function handleBorrow(isbn) {
  message.value = ''
 
  //前端先做一次簡單檢查
  const token = localStorage.getItem('token')
  if (!token) {
    message.value = '請先登入才能借閱書籍'
    messageType.value = 'error'
    return
  }
 
  borrowingIsbn.value = isbn
 
  try {
    const response = await apiClient.post('/borrowing/borrow', { isbn })
    message.value = `借閱成功！（${response.data.message}）`
    messageType.value = 'success'
 
    //借閱成功後重新抓取書籍列表，讓「借閱」按鈕即時變成「出借中」
    await fetchBooks()
 
  } catch (error) {
    if (error.response && error.response.data && error.response.data.message) {
      message.value = error.response.data.message
    } else {
      message.value = '借閱失敗，請稍後再試'
    }
    messageType.value = 'error'
  } finally {
    borrowingIsbn.value = null
  }
}
 
// onMounted:這個頁面元件「掛載完成」時自動執行一次，用來在頁面剛顯示時就載入資料
onMounted(() => {
  fetchBooks()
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
 
.unavailable {
  background-color: #e0e0e0;
  color: #757575;
}
 
.success {
  color: #2e7d32;
}
 
.error {
  color: #d32f2f;
}
</style>