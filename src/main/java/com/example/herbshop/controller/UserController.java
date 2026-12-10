package com.example.herbshop.controller;

import com.example.herbshop.entity.User;
import com.example.herbshop.service.UserService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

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

    // 获取验证码：去掉11位长度校验，适配你数据库7位手机号
    @ResponseBody
    @PostMapping("/getCode")
    public String getCode(String phone, HttpSession session){
        if(phone == null || phone.isBlank()){
            return "手机号不能为空";
        }
        userService.generateSmsCode(phone, session);
        return "success";
    }

    // ==========这里加try-catch捕获密码校验异常！==========
    @PostMapping("/register")
    public String register(User user, Model model){
        try {
            boolean ok = userService.register(user);
            if(ok){
                model.addAttribute("msg","注册成功，请登录");
                return "login";
            }else{
                model.addAttribute("msg","注册失败");
                return "register";
            }
        }catch (Exception e){
            // 密码强度报错、重复用户名等异常都会走到这里，返回注册页提示
            model.addAttribute("msg", e.getMessage());
            return "register";
        }
    }

    @PostMapping("/login")
    public String login(String username, String password, String code, Model model, HttpSession session){
        try {
            User loginUser = userService.login(username, password, String.valueOf(code), session);
            session.setAttribute("loginUser", loginUser);
            // 登录成功跳中药列表
            return "redirect:/herb/list";
        }catch (Exception e){
            model.addAttribute("msg", e.getMessage());
            model.addAttribute("username", username);
            return "login";
        }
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