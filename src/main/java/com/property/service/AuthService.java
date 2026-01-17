package com.property.service;

import com.property.dto.AuthResponse;
import com.property.dto.LoginRequest;
import com.property.dto.RegisterRequest;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
    AuthResponse refreshToken(String refreshToken);
}
