package com.projectlearn.utilities;

import org.springframework.security.crypto.bcrypt.BCrypt;

public class PasswordUtil {

    // Hàm mã hóa mật khẩu khi đăng ký (tương đương PasswordHelper.HashPassword)
    public static String hashPassword(String password) {
        return BCrypt.hashpw(password, BCrypt.gensalt());
    }

    // Hàm kiểm tra mật khẩu khi đăng nhập (tương đương PasswordHelper.VerifyPassword)[cite: 1]
    public static boolean verifyPassword(String password, String hash) {
        try {
            return BCrypt.checkpw(password, hash);
        } catch (Exception e) {
            return false;
        }
    }
}