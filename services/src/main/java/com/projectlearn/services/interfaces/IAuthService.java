package com.projectlearn.services.interfaces;

import com.projectlearn.request.LoginRequest;
import com.projectlearn.request.RegisterRequest;
import com.projectlearn.response.BaseResponse;

public interface IAuthService {
    BaseResponse<String> login(LoginRequest request);
    BaseResponse<Void> register(RegisterRequest request);
}