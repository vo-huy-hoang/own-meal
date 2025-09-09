package com.example.own_meal.service;

import com.example.own_meal.authentication.*;
import org.springframework.security.core.Authentication;

public interface IAuthService {
    AuthenticationResponse authenticate (AuthenticationRequest authenticationRequest);
    RegisterResponse register(RegisterRequest registerRequest);

    String sendOtp(String email);

    String requestPasswordReset(String email);

    Boolean verifyOtp(String email, String code);

    String changePassword(RequestPasswordReset requestPasswordReset);
}
