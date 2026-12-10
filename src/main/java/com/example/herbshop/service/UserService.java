package com.example.herbshop.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.example.herbshop.entity.User;
import jakarta.servlet.http.HttpSession;

public interface UserService extends IService<User> {
    boolean register(User user);
    User login(String username, String password, String code, HttpSession session);
    void generateSmsCode(String phone, HttpSession session);
    User getUserById(Long id);
    User getUserByUsername(String username);
}