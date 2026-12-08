package com.skillbridge.service;

import com.skillbridge.dto.LoginRequest;
import com.skillbridge.dto.LoginResponse;

public interface AuthService {

    LoginResponse login(LoginRequest request);
}