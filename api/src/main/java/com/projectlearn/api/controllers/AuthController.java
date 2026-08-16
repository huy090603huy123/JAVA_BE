package com.projectlearn.api.controllers;

import com.projectlearn.models.request.LoginRequest;
import com.projectlearn.models.request.RegisterRequest;
import com.projectlearn.models.response.BaseResponse;
import com.projectlearn.services.interfaces.IAuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final IAuthService authService;

    public AuthController(IAuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<BaseResponse<String>> login(@Valid @RequestBody LoginRequest request) {
        BaseResponse<String> result = authService.login(request);
        if (result.isSuccess()) {
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.badRequest().body(result);
    }

    @PostMapping("/register")
    public ResponseEntity<BaseResponse<Void>> register(@Valid @RequestBody RegisterRequest request) {
        BaseResponse<Void> result = authService.register(request);
        if (result.isSuccess()) {
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.badRequest().body(result);
    }

}

