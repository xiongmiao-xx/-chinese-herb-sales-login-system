package com.example.herbshop.controller;

import com.example.herbshop.entity.User;
import com.example.herbshop.service.UserService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
<<<<<<< HEAD
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
=======
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
>>>>>>> ed8cd209bd6d96962219eeff0bb0b9a40e51787e

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService userService;

    @GetMapping("/toLogin")
    public String toLogin(){
        return "login";
    }

    @GetMapping("/toRegister")
    public String toRegister(){
        return "register";
    }

    @ResponseBody
    @PostMapping("/getCode")
    public String getCode(String phone, HttpSession session){
        if(phone == null || phone.isBlank()){
            return "手机号不能为空";
        }
        userService.generateSmsCode(phone, session);
        return "success";
    }

    @PostMapping("/register")
    public String register(User user, Map<String,Object> map){
        try {
            boolean ok = userService.register(user);
            if(ok){
                map.put("msg","注册成功，请登录");
                return "login";
            }else{
                map.put("msg","注册失败");
                return "register";
            }
        }catch (Exception e){
            map.put("msg", e.getMessage());
            return "register";
        }
    }

    @ResponseBody
    @PostMapping("/login")
    public Map<String,Object> login(String username, String password, String code, HttpSession session){
        Map<String,Object> result = new HashMap<>();
        try {
            // 空参数 → 500
            if (username == null || username.isBlank() || password == null || password.isBlank()) {
                result.put("code", 500);
                result.put("msg", "账号或密码不能为空");
                return result;
            }
            User loginUser = userService.login(username, password, code, session);
            session.setAttribute("loginUser", loginUser);
            // 成功 → 200
            result.put("code", 200);
            result.put("msg", "登录成功");
            result.put("data", loginUser);
        } catch (Exception e) {
            // 校验失败、账号不存在 → 404
            result.put("code", 404);
            result.put("msg", e.getMessage());
        }
        return result;
    }
    @GetMapping("/{id}")
    @ResponseBody
    public User getUserById(@PathVariable Long id){
        return userService.getUserById(id);
    }

    @GetMapping("/byUsername")
    @ResponseBody
    public User getUserByUsername(@RequestParam("username") String username){
        return userService.getUserByUsername(username);
    }
}