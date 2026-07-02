<template>
  <div class="page">
    <h2>註冊</h2>
 
    <form @submit.prevent="handleRegister">
      <div class="field">
        <label>手機號碼</label>
        <input v-model="phoneNumber" type="text" placeholder="09xxxxxxxx" />
      </div>
 
      <div class="field">
        <label>使用者名稱</label>
        <input v-model="userName" type="text" />
      </div>
 
      <div class="field">
        <label>密碼</label>
        <input v-model="password" type="password" />
      </div>
 
      <p v-if="errorMessage" class="error">{{ errorMessage }}</p>
      <p v-if="successMessage" class="success">{{ successMessage }}</p>
 
      <button type="submit" :disabled="isLoading">
        {{ isLoading ? '註冊中...' : '註冊' }}
      </button>
    </form>
 
    <p>已經有帳號了？<router-link to="/login">前往登入</router-link></p>
  </div>
</template>
 
<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import apiClient from '../api/axios'
 
const router = useRouter()
 
const phoneNumber = ref('')
const userName = ref('')
const password = ref('')
const errorMessage = ref('')
const successMessage = ref('')
const isLoading = ref(false)
 
async function handleRegister() {
  errorMessage.value = ''
  successMessage.value = ''
  isLoading.value = true
 
  try {
    await apiClient.post('/users/register', {
      phoneNumber: phoneNumber.value,
      userName: userName.value,
      password: password.value
    })
 
    successMessage.value = '註冊成功！2秒後將自動導向登入頁...'
 
    // 稍微停頓一下讓使用者看到成功訊息，再導向登入頁
    setTimeout(() => {
      router.push('/login')
    }, 2000)
 
  } catch (error) {
    if (error.response && error.response.data && error.response.data.message) {
      errorMessage.value = error.response.data.message
    } else {
      errorMessage.value = '註冊失敗，請稍後再試'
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
 
.success {
  color: #2e7d32;
  font-size: 14px;
}
</style>