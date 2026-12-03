package com.example.herbshop.util;



import at.favre.lib.crypto.bcrypt.BCrypt;

public class BCryptUtil {

    // 密码加密
    public static String encrypt(String password) {
        return BCrypt.withDefaults().hashToString(12, password.toCharArray());
    }

    // 密码校验：输入明文 和 数据库密文对比
    public static boolean verify(String rawPwd, String hashPwd) {
        BCrypt.Result result = BCrypt.verifyer().verify(rawPwd.toCharArray(), hashPwd);
        return result.verified;
    }
}
