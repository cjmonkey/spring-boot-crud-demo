package com.example.demo.service;

import com.example.demo.mapper.UserMapper;
import com.example.demo.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    // 获取所有用户
    public List<User> findAll() {
        return userMapper.findAll();
    }

    // 根据 ID 获取用户
    public User findById(Long id) {
        return userMapper.findById(id);
    }

    // 根据 Email 获取用户
    public User findByEmail(String email) {
        return userMapper.findByEmail(email);
    }

    // 根据 Username 获取用户
    public User findByUsername(String username) {
        return userMapper.findByUsername(username);
    }

    // 插入用户
    public void insertUser(User user) {
        userMapper.insertUser(user);
    }

    // 更新用户
    public void updateUser(User user) {
        userMapper.updateUser(user);
    }

    // 删除用户
    public void deleteUser(Long id) {
        userMapper.deleteUser(id);
    }
}
