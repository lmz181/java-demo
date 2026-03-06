import axios from 'axios'
import { ElMessage } from 'element-plus'
import { useUserStore } from '../stores/user'
import router from '../router'

// 创建axios实例
const request = axios.create({
  baseURL: '/api',
  timeout: 10000
})

// 请求拦截器
request.interceptors.request.use(
  (config) => {
    // 从Pinia获取用户Token
    const userStore = useUserStore()
    if (userStore.token) {
      config.headers.Authorization = `Bearer ${userStore.token}`
    }
    return config
  },
  (error) => {
    return Promise.reject(error)
  }
)

// 响应拦截器
request.interceptors.response.use(
  (response) => {
    const res = response.data
    // 如果响应已经是对象或数组，直接返回（兼容后端直接返回实体的情况）
    if (typeof res === 'object' && res !== null && !res.code) {
      return res
    }
    // 如果响应码不是200，说明请求失败
    if (res.code !== 200) {
      ElMessage.error(res.msg || '请求失败')
      // 401表示未登录或Token过期
      if (res.code === 401) {
        const userStore = useUserStore()
        userStore.clearUserInfo()
        router.push('/login')
      }
      return Promise.reject(new Error(res.msg || '请求失败'))
    }
    return res.data
  },
  (error) => {
    ElMessage.error(error.response?.data?.msg || '网络错误')
    return Promise.reject(error)
  }
)

export default request