package com.app.quizone_backend.service;

import com.app.quizone_backend.entity.Users;

public interface OtpService {
    void generateOtp(Users savedUser);
}
