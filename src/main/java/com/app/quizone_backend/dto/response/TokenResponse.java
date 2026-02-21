package com.app.quizone_backend.dto.response;

import java.time.LocalDateTime;

public class TokenResponse {
    private String token;
    private String refreshToken;
    private LocalDateTime createdAt;

    public static TokenResponse setTokenResponse(String token, String refreshToken) {
        TokenResponse tokenResponse = new TokenResponse();
        tokenResponse.setToken(token);
        tokenResponse.setRefreshToken(refreshToken);
        tokenResponse.setCreatedAt(LocalDateTime.now());
        return tokenResponse;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
