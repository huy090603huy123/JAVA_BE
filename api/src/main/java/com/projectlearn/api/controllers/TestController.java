package com.projectlearn.api.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping("/ping")
    public String ping() {
        return "Chào mừng bạn đến với Kiến trúc Java Spring Boot Multi-Module giống hệt C#!";
    }
}