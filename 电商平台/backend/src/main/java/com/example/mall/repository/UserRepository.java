package com.example.mall.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.mall.entity.User;

/**
 * 用户数据访问接口
 */
public interface UserRepository extends BaseMapper<User> {
    
    /**
     * 根据用户名和密码查询用户
     */
    default User findByUsernameAndPassword(String username, String password) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", username)
               .eq("password", password);
        return selectOne(wrapper);
    }
    
    /**
     * 根据用户名查询用户
     */
    default User findByUsername(String username) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", username);
        return selectOne(wrapper);
    }
}
