package com.rakesh.careeraccelerator.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rakesh.careeraccelerator.dto.LoginRequest;
import com.rakesh.careeraccelerator.dto.LoginResponse;
import com.rakesh.careeraccelerator.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(
            AuthService authService) {

        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody
            LoginRequest request) {

        return authService.login(
                request);
    }
}