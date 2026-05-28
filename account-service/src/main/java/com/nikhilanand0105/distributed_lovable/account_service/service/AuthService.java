package com.nikhilanand0105.distributed_lovable.account_service.service;


import com.nikhilanand0105.distributed_lovable.account_service.dto.auth.AuthResponse;
import com.nikhilanand0105.distributed_lovable.account_service.dto.auth.LoginRequest;
import com.nikhilanand0105.distributed_lovable.account_service.dto.auth.SignupRequest;

public interface AuthService {
    AuthResponse signup(SignupRequest request);

    AuthResponse login(LoginRequest request);
}
