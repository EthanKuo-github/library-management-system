import axios from 'axios'
 
const apiClient = axios.create({
  baseURL: 'http://localhost:8080/api',
  headers: {
    'Content-Type': 'application/json'
  }
})
 
//自動把登入時拿到、存在localStorage的token加到 Authorization Header，
apiClient.interceptors.request.use((config) => {
  const token = localStorage.getItem('token')
  if (token) {
    config.headers.Authorization = `Bearer ${token}`
  }
  return config
})
 

//統一處理錯誤
apiClient.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response && error.response.status === 401) {
      //token無效或過期，清除本地資料並導回登入頁
      localStorage.removeItem('token')
      localStorage.removeItem('userName')
      window.location.href = '/login'
    }
    return Promise.reject(error)
  }
)
 
export default apiClient