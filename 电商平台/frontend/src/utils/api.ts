import request from './request'

// 用户相关API
export const userApi = {
  // 登录
  login: (data: { username: string; password: string }) => {
    return request({ 
      url: '/users/login', 
      method: 'post', 
      data 
    })
  },
  
  // 注册
  register: (data: { username: string; password: string; email: string; phone: string }) => {
    return request({ 
      url: '/users/register', 
      method: 'post', 
      data 
    })
  },
  
  // 获取用户列表
  getUsers: () => {
    return request({ 
      url: '/users', 
      method: 'get' 
    })
  },
  
  // 获取用户信息
  getUserInfo: (id: number) => {
    return request({ 
      url: `/users/${id}`, 
      method: 'get' 
    })
  },
  
  // 退出登录
  logout: () => {
    return request({ 
      url: '/users/logout', 
      method: 'post' 
    })
  },
  
  // 更新用户
  updateUser: (id: number, data: any) => {
    return request({ 
      url: `/users/${id}`, 
      method: 'put', 
      data 
    })
  },
  
  // 删除用户
  deleteUser: (id: number) => {
    return request({ 
      url: `/users/${id}`, 
      method: 'delete' 
    })
  }
}

// 商品相关API
export const productApi = {
  // 获取商品列表
  getProducts: () => {
    return request({ 
      url: '/products', 
      method: 'get' 
    })
  },
  
  // 获取商品详情
  getProductDetail: (id: number) => {
    return request({ 
      url: `/products/${id}`, 
      method: 'get' 
    })
  },
  
  // 根据分类获取商品
  getProductsByCategory: (categoryId: number) => {
    return request({ 
      url: `/products/category/${categoryId}`, 
      method: 'get' 
    })
  }
}

// 分类相关API
export const categoryApi = {
  // 获取分类列表
  getCategories: () => {
    return request({ 
      url: '/categories', 
      method: 'get' 
    })
  }
}
