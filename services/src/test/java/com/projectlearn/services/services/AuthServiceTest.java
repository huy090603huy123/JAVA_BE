package com.projectlearn.services.services;

import com.projectlearn.domain.User;
import com.projectlearn.request.LoginRequest;
import com.projectlearn.response.BaseResponse;
import com.projectlearn.repositories.interfaces.IUserRepository;
import com.projectlearn.utilities.JwtUtil;
import com.projectlearn.utilities.PasswordUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AuthServiceTest {

    @Mock
    private IUserRepository userRepository;

    @InjectMocks
    private AuthService authService;

    // Thiết lập các biến môi trường (@Value) trước mỗi test
    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(authService, "jwtKey", "MySecretKey12345");
        ReflectionTestUtils.setField(authService, "jwtIssuer", "ProjectLearnIssuer");
        ReflectionTestUtils.setField(authService, "jwtAudience", "ProjectLearnAudience");
    }


    @Test
    void testLogin_ShouldReturnToken_WhenCredentialsAreValid() {
        // 1. Arrange (Chuẩn bị)
        LoginRequest request = new LoginRequest();
        request.setUsername("huy1234");
        request.setPassword("123456");

        User mockUser = new User();
        mockUser.setUsername("huy1234");
        mockUser.setPasswordHash("hashed_123456");

        when(userRepository.getUserByUsername("huy1234")).thenReturn(Optional.of(mockUser));

        // Dùng try-with-resources để làm giả (mock) các hàm static một cách an toàn
        try (MockedStatic<PasswordUtil> mockedPasswordUtil = mockStatic(PasswordUtil.class);
             MockedStatic<JwtUtil> mockedJwtUtil = mockStatic(JwtUtil.class)) {

            // Giả lập kiểm tra mật khẩu thành công
            mockedPasswordUtil.when(() -> PasswordUtil.verifyPassword("123456", "hashed_123456"))
                    .thenReturn(true);

            // Giả lập tạo token
            mockedJwtUtil.when(() -> JwtUtil.generateJwtToken(mockUser, "MySecretKey12345", "ProjectLearnIssuer", "ProjectLearnAudience"))
                    .thenReturn("fake.jwt.token");

            // 2. Act (Thực thi)
            BaseResponse<String> response = authService.login(request);

            // 3. Assert (Kiểm chứng)
            assertTrue(response.isSuccess());
            assertEquals("Đăng nhập thành công", response.getMessage());
            assertEquals("fake.jwt.token", response.getData());
        }
    }

    // ==========================================
    // TC02: TÀI KHOẢN KHÔNG TỒN TẠI
    // ==========================================
    @Test
    void testLogin_ShouldReturnFail_WhenUserNotFound() {
        // 1. Arrange
        LoginRequest request = new LoginRequest();
        request.setUsername("ghost_user");
        request.setPassword("123456");

        when(userRepository.getUserByUsername("ghost_user")).thenReturn(Optional.empty());

        // 2. Act
        BaseResponse<String> response = authService.login(request);

        // 3. Assert
        assertFalse(response.isSuccess());
        assertEquals("Tài khoản hoặc mật khẩu không chính xác.", response.getMessage());
        assertNull(response.getData());
    }

    // ==========================================
    // TC03: SAI MẬT KHẨU
    // ==========================================
    @Test
    void testLogin_ShouldReturnFail_WhenPasswordIsWrong() {
        // 1. Arrange
        LoginRequest request = new LoginRequest();
        request.setUsername("admin");
        request.setPassword("wrong_password");

        User mockUser = new User();
        mockUser.setUsername("admin");
        mockUser.setPasswordHash("hashed_123456");

        when(userRepository.getUserByUsername("admin")).thenReturn(Optional.of(mockUser));

        // Mock static class PasswordUtil để nó trả về false khi truyền sai mật khẩu
        try (MockedStatic<PasswordUtil> mockedPasswordUtil = mockStatic(PasswordUtil.class)) {
            mockedPasswordUtil.when(() -> PasswordUtil.verifyPassword("wrong_password", "hashed_123456"))
                    .thenReturn(false);

            // 2. Act
            BaseResponse<String> response = authService.login(request);

            // 3. Assert
            assertFalse(response.isSuccess());
            assertEquals("Tài khoản hoặc mật khẩu không chính xác.", response.getMessage());
            assertNull(response.getData());
        }
    }
}