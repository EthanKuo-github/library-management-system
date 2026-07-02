<template>
  <div id="app">
    <nav class="navbar">
      <router-link to="/books">書籍列表</router-link>
      <router-link to="/my-records">我的借閱紀錄</router-link>
 
      <span class="spacer"></span>
 
      <template v-if="isLoggedIn">
        <span class="user-name">你好，{{ userName }}</span>
        <button @click="handleLogout">登出</button>
      </template>
      <template v-else>
        <router-link to="/login">登入</router-link>
        <router-link to="/register">註冊</router-link>
      </template>
    </nav>
 
    <main>
      <router-view />
    </main>
  </div>
</template>
 
<script setup>
import { computed } from 'vue'
import { useRouter } from 'vue-router'
 
const router = useRouter()
 
// 用 localStorage 裡有沒有 token 來判斷目前是否為登入狀態
const isLoggedIn = computed(() => !!localStorage.getItem('token'))
const userName = computed(() => localStorage.getItem('userName') || '')
 
function handleLogout() {
  localStorage.removeItem('token')
  localStorage.removeItem('userName')
  localStorage.removeItem('userId')
  router.push('/login')
  // 重新整理，讓導覽列的登入狀態立即更新
  window.location.reload()
}
</script>
 
<style>
.navbar {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 16px 24px;
  background-color: #2c3e50;
}
 
.navbar a {
  color: white;
  text-decoration: none;
}
 
.navbar a.router-link-active {
  font-weight: bold;
  text-decoration: underline;
}
 
.spacer {
  flex-grow: 1;
}
 
.user-name {
  color: white;
}
 
.navbar button {
  padding: 6px 12px;
  cursor: pointer;
}
 
main {
  padding: 24px;
}
 
.page {
  max-width: 600px;
  margin: 0 auto;
}
</style>