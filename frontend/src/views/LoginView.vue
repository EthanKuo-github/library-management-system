<template>
  <div class="page">
    <h2>登入</h2>
 
    <form @submit.prevent="handleLogin">
      <div class="field">
        <label>手機號碼</label>
        <input v-model="phoneNumber" type="text" placeholder="09xxxxxxxx" />
      </div>
 
      <div class="field">
        <label>密碼</label>
        <input v-model="password" type="password" />
      </div>
 
      <!-- 錯誤訊息只在有內容時才顯示 -->
      <p v-if="errorMessage" class="error">{{ errorMessage }}</p>
 
      <button type="submit" :disabled="isLoading">
        {{ isLoading ? '登入中...' : '登入' }}
      </button>
    </form>
 
    <p>還沒有帳號嗎？<router-link to="/register">前往註冊</router-link></p>
  </div>
</template>
 
<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import apiClient from '../api/axios'
 
const router = useRouter()
 
const phoneNumber = ref('')
const password = ref('')
const errorMessage = ref('')
const isLoading = ref(false)
 
async function handleLogin() {
  errorMessage.value = ''
  isLoading.value = true
 
  try {
    const response = await apiClient.post('/users/login', {
      phoneNumber: phoneNumber.value,
      password: password.value
    })
 
    //登入成功:把後端回傳的資料存進localStorage
    const { token, userId, userName } = response.data
    localStorage.setItem('token', token)
    localStorage.setItem('userId', userId)
    localStorage.setItem('userName', userName)
 
    //導向書籍列表頁，並重新整理讓導覽列的登入狀態立即更新
    router.push('/books')
    window.location.reload()
 
  } catch (error) {
    //後端在GlobalExceptionHandler統一回傳 { status, message, timestamp }
    if (error.response && error.response.data && error.response.data.message) {
      errorMessage.value = error.response.data.message
    } else {
      errorMessage.value = '登入失敗，請稍後再試'
    }
  } finally {
    isLoading.value = false
  }
}
</script>
 
<style scoped>
.field {
  margin-bottom: 12px;
  display: flex;
  flex-direction: column;
  gap: 4px;
}
 
input {
  padding: 8px;
  font-size: 14px;
}
 
button {
  padding: 8px 20px;
  cursor: pointer;
}
 
button:disabled {
  cursor: not-allowed;
  opacity: 0.6;
}
 
.error {
  color: #d32f2f;
  font-size: 14px;
}
</style>