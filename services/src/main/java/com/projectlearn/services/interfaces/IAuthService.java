package com.projectlearn.services.interfaces;

import com.projectlearn.models.request.LoginRequest;
import com.projectlearn.models.request.RegisterRequest;
import com.projectlearn.models.response.BaseResponse;

import java.util.Map;

public interface IAuthService {
    BaseResponse<String> login(LoginRequest request);
    BaseResponse<Void> register(RegisterRequest request);
}