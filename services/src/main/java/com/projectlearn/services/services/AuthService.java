package com.projectlearn.services.services;

import com.projectlearn.models.domain.User;
import com.projectlearn.models.request.LoginRequest;
import com.projectlearn.models.request.RegisterRequest;
import com.projectlearn.models.response.BaseResponse;
import com.projectlearn.repositories.interfaces.IUserRepository;
import com.projectlearn.services.interfaces.IAuthService;
import com.projectlearn.utilities.JwtUtil;
import com.projectlearn.utilities.PasswordUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
@Service
public class AuthService implements IAuthService {

    private final IUserRepository userRepository;

    @Value("${jwt.secret}")
    private String jwtKey;

    @Value("${jwt.issuer:ProjectLearnIssuer}")
    private String jwtIssuer;

    @Value("${jwt.audience:ProjectLearnAudience}")
    private String jwtAudience;

    public AuthService(IUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public BaseResponse<String> login(LoginRequest request) {
        BaseResponse<String> response = new BaseResponse<>();

        // Kiểm tra sự tồn tại của username trong database
        Optional<User> userOpt = userRepository.getUserByUsername(request.getUsername());
        if (userOpt.isEmpty()) {
            response.setSuccess(false);
            response.setMessage("Tài khoản hoặc mật khẩu không chính xác.");
            return response;
        }

        User user = userOpt.get();

        // Kiểm tra tính hợp lệ của mật khẩu đã mã hóa[cite: 1]
        if (!PasswordUtil.verifyPassword(request.getPassword(), user.getPasswordHash())) {
            response.setSuccess(false);
            response.setMessage("Tài khoản hoặc mật khẩu không chính xác.");
            return response;
        }

        // Sinh JWT Token khi đăng nhập thành công[cite: 1]
        String token = JwtUtil.generateJwtToken(user, jwtKey, jwtIssuer, jwtAudience);

        response.setSuccess(true);
        response.setMessage("Đăng nhập thành công");
        response.setData(token);
        return response;
    }

    @Override
    public BaseResponse<Void> register(RegisterRequest request) {
        BaseResponse<Void> response = new BaseResponse<>();

        try {
            // 1. Kiểm tra xem Username đã tồn tại chưa
            Optional<User> existingUser = userRepository.getUserByUsername(request.getUsername());
            if (existingUser.isPresent()) {
                response.setSuccess(false);
                response.setMessage("Tên đăng nhập đã tồn tại.");
                return response;
            }

            // 2. Băm mật khẩu bằng BCrypt
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            String hashedPassword = encoder.encode(request.getPassword());

            // 3. Gọi Store Procedure lưu vào Database
            // Nếu câu lệnh này chạy xong mà không throw Exception nghĩa là thành công tuyệt đối
            userRepository.createAccount(
                    request.getUsername(),
                    hashedPassword,
                    request.getFullName()
            );

            response.setSuccess(true);
            response.setMessage("Đăng ký tài khoản thành công!");

        } catch (Exception e) {
            e.printStackTrace();
            response.setSuccess(false);
            response.setMessage("Lỗi khi lưu vào cơ sở dữ liệu: " + e.getMessage());
        }

        return response;
    }
}