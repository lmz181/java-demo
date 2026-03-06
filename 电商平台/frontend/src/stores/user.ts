import { defineStore } from 'pinia'
import { ref, computed } from 'vue'

// 定义用户状态管理
export const useUserStore = defineStore('user', () => {
  // 用户Token
  const token = ref<string>(localStorage.getItem('token') || '')
  // 用户信息
  const userInfo = ref<any>(null)

  // 是否已登录
  const isLoggedIn = computed(() => !!token.value)

  // 设置Token
  const setToken = (newToken: string) => {
    token.value = newToken
    localStorage.setItem('token', newToken)
  }

  // 设置用户信息
  const setUserInfo = (info: any) => {
    userInfo.value = info
  }

  // 清除用户信息（退出登录）
  const clearUserInfo = () => {
    token.value = ''
    userInfo.value = null
    localStorage.removeItem('token')
  }

  return {
    token,
    userInfo,
    isLoggedIn,
    setToken,
    setUserInfo,
    clearUserInfo
  }
})