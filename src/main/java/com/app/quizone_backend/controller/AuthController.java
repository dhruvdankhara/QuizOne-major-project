package com.app.quizone_backend.controller;

import com.app.quizone_backend.dto.request.*;
import com.app.quizone_backend.dto.response.ApiResponse;
import com.app.quizone_backend.dto.response.SignupResponse;
import com.app.quizone_backend.dto.response.TokenResponse;
import com.app.quizone_backend.enums.message.SuccessMessageEnum;
import com.app.quizone_backend.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<Object> signup(@RequestBody SignupRequest signupRequest, HttpServletRequest request){
        SignupResponse signupResponse = authService.signup(signupRequest);

        return ApiResponse.setResponse(SuccessMessageEnum.USER_SIGNUP_SUCCESSFULLY.getValue(), signupResponse, HttpStatus.OK, request);
    }

    @PostMapping("/login")
    public ResponseEntity<Object> login(@RequestBody LoginRequest loginRequest, HttpServletRequest request) {
        TokenResponse tokenResponse = authService.login(loginRequest);
        return ApiResponse.setResponse(SuccessMessageEnum.USER_LOGIN_SUCCESSFULLY.getValue(), null, HttpStatus.OK, request);
    }

    @PostMapping("/otp-verification")
    public ResponseEntity<Object> verifyOtp(@RequestBody OtpVerificationRequest otpVerificationRequest, HttpServletRequest request){
        TokenResponse tokenResponse = authService.verifyOtp(otpVerificationRequest);

        return ApiResponse.setResponse(SuccessMessageEnum.OTP_VERIFICATION_SUCCESSFULLY.getValue(), tokenResponse, HttpStatus.OK, request);
    }

    @PostMapping("/refresh-accesstoken")
    public ResponseEntity<Object> refreshAccessToken(@RequestBody RefreshTokenRequest refreshTokenRequest, HttpServletRequest request){
        TokenResponse tokenResponse = authService.refreshAccessToken(refreshTokenRequest);

        return ApiResponse.setResponse(SuccessMessageEnum.TOKEN_REFRESH_SUCCESSFULLY.getValue(),  tokenResponse, HttpStatus.OK, request);
    }
}
