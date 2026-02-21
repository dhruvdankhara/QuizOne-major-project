package com.app.quizone_backend.service;

import com.app.quizone_backend.entity.RefreshToken;

public interface RefreshTokenService {
    RefreshToken generateToken(String userId);

    RefreshToken verifyRefreshToken(String refreshToken);
}
