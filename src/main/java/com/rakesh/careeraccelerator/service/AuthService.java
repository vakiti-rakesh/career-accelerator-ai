package com.rakesh.careeraccelerator.service;

import com.rakesh.careeraccelerator.dto.LoginRequest;
import com.rakesh.careeraccelerator.dto.LoginResponse;

public interface AuthService {

    LoginResponse login(
            LoginRequest request);
}