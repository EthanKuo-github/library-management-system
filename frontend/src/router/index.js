import { createRouter, createWebHistory } from 'vue-router'
import LoginView from '../views/LoginView.vue'
import RegisterView from '../views/RegisterView.vue'
import BookListView from '../views/BookListView.vue'
import MyRecordsView from '../views/MyRecordsView.vue'
 
const routes = [
  { path: '/', redirect: '/books' },
  { path: '/login', name: 'login', component: LoginView },
  { path: '/register', name: 'register', component: RegisterView },
  { path: '/books', name: 'books', component: BookListView },
  {
    path: '/my-records',
    name: 'my-records',
    component: MyRecordsView,
    meta: { requiresAuth: true } //標記這個頁面需要登入才能進入
  }
]
 
const router = createRouter({
  history: createWebHistory(),
  routes
})
 
//每次要切換頁面前都會先檢查，如果目標頁面需要登入但沒有token，就攔截下來、導回登入頁
router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  if (to.meta.requiresAuth && !token) {
    next('/login')
  } else {
    next()
  }
})
 
export default router