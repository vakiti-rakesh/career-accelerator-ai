package com.rakesh.careeraccelerator.service.impl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.rakesh.careeraccelerator.dto.LoginRequest;
import com.rakesh.careeraccelerator.dto.LoginResponse;
import com.rakesh.careeraccelerator.entity.User;
import com.rakesh.careeraccelerator.repository.UserRepository;
import com.rakesh.careeraccelerator.security.JwtService;
import com.rakesh.careeraccelerator.service.AuthService;

@Service
public class AuthServiceImpl
        implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthServiceImpl(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Override
    public LoginResponse login(
            LoginRequest request) {

        User user =
                userRepository.findByEmail(
                                request.getEmail())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Invalid Email"));

        boolean matches =
                passwordEncoder.matches(
                        request.getPassword(),
                        user.getPassword());

        if (!matches) {
            throw new RuntimeException(
                    "Invalid Password");
        }

        String token =
                jwtService.generateToken(
                        user.getEmail());

        return new LoginResponse(token);
    }
}