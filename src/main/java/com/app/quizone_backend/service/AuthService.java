package com.app.quizone_backend.service;

import com.app.quizone_backend.dto.request.LoginRequest;
import com.app.quizone_backend.dto.request.OtpVerificationRequest;
import com.app.quizone_backend.dto.request.RefreshTokenRequest;
import com.app.quizone_backend.dto.request.SignupRequest;
import com.app.quizone_backend.dto.response.SignupResponse;
import com.app.quizone_backend.dto.response.TokenResponse;
import com.app.quizone_backend.entity.Users;

public interface AuthService {
    SignupResponse signup(SignupRequest signupRequest);

    TokenResponse login(LoginRequest loginRequest);

    TokenResponse verifyOtp(OtpVerificationRequest otpVerificationRequest);

    TokenResponse refreshAccessToken(RefreshTokenRequest refreshTokenRequest);
}
