package com.skillbridge.service;

import com.skillbridge.dto.RegisterRequest;
import com.skillbridge.dto.RegisterResponse;

public interface UserService {

    RegisterResponse registerUser(RegisterRequest request);
}