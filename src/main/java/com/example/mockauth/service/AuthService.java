package com.example.mockauth.service;

import com.example.mockauth.model.LoginResponse;
import com.example.mockauth.request.LoginRequest;

public interface AuthService {
    LoginResponse login(LoginRequest request);
}
