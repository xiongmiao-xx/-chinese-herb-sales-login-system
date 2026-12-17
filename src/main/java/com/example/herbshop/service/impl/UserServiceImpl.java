package com.example.herbshop.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.example.herbshop.entity.User;
import com.example.herbshop.mapper.UserMapper;
import com.example.herbshop.service.UserService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Resource
    private PasswordEncoder passwordEncoder;

    /**
     * 密码校验：≥8位，包含大写、小写、特殊字符
     */
    private void checkPwdStrength(String pwd) {
        if (pwd.length() < 8) {
            throw new RuntimeException("密码长度不能少于8位");
        }
        boolean hasUpper = pwd.matches(".*[A-Z].*");
        boolean hasLower = pwd.matches(".*[a-z].*");
        boolean hasSpecial = pwd.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?].*");

        if (!hasUpper) {
            throw new RuntimeException("密码必须包含大写字母");
        }
        if (!hasLower) {
            throw new RuntimeException("密码必须包含小写字母");
        }
        if (!hasSpecial) {
            throw new RuntimeException("密码必须包含特殊字符 !@#$%^&* 等");
        }
    }

    @Override
    public boolean register(User user) {
        checkPwdStrength(user.getPassword());
        String encodePwd = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodePwd);
        return save(user);
    }

    @Override
    public User login(String username, String password, String code, HttpSession session) {
        String realCode = (String) session.getAttribute("smsCode:" + username);
        if (realCode == null || !realCode.equals(code)) {
            throw new RuntimeException("验证码错误");
        }
        User user = getOne(new LambdaQueryWrapper<User>().eq(User::getUsername, username));
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("密码错误");
        }
        return user;
    }

    @Override
    public void generateSmsCode(String phone, HttpSession session) {
        int code = 100000 + new Random().nextInt(900000);
        System.out.println("【手机号：" + phone + "】模拟短信验证码：" + code);
        session.setAttribute("smsCode:" + phone, String.valueOf(code));
    }

    @Override
    public User getUserById(Long id) {
        return getById(id);
    }
    @Override
    public User getUserByUsername(String username) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, username);
        return getOne(wrapper);
    }
    @Override
    public boolean batchUpdateStatus(List<Long> idList, Integer status) {
        LambdaUpdateWrapper<User> wrapper = new LambdaUpdateWrapper<>();
        wrapper.in(User::getId, idList)
                .set(User::getStatus, status);
        return update(wrapper);
    }
}