package com.projectlearn.models.response;

import lombok.Data;

@Data
public class BaseResponse<T> {
    private boolean success;
    private String message;
    private T data;

    // Constructor mặc định
    public BaseResponse() {}

    // Constructor tiện ích cho phản hồi nhanh
    public BaseResponse(boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }
}