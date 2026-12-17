package com.example.herbshop.service;


import com.baomidou.mybatisplus.spring.service.IService;
import com.example.herbshop.entity.User;
import jakarta.servlet.http.HttpSession;
import java.util.List;

public interface UserService extends IService<User> {
    boolean register(User user);
    User login(String username, String password, String code, HttpSession session);
    void generateSmsCode(String phone, HttpSession session);
    User getUserById(Long id);
    User getUserByUsername(String username);

    /**
     * 批量修改账号状态
     * @param idList 用户id集合
     * @param status 目标状态
     * @return 是否成功
     */
    boolean batchUpdateStatus(List<Long> idList, Integer status);
}