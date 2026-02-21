package com.app.quizone_backend.service.serviceImpl;

import com.app.quizone_backend.entity.RefreshToken;
import com.app.quizone_backend.exception.NotFoundException;
import com.app.quizone_backend.exception.UnauthorizedException;
import com.app.quizone_backend.repository.RefreshTokenRepository;
import com.app.quizone_backend.service.RefreshTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class RefreshTokenServiceImpl implements RefreshTokenService {
    @Autowired
    private RefreshTokenRepository refreshTokenRepository;

    private static final int REFRESH_TOKEN_DAYS = 7;

    @Override
    @Transactional
    public RefreshToken generateToken(String userId) {
        RefreshToken dbRefreshToken = refreshTokenRepository.findByUserId(userId);

        RefreshToken refreshToken;
        if (dbRefreshToken == null) {
            refreshToken = new RefreshToken();
            refreshToken.setUserId(userId);
            refreshToken.setRefreshToken(UUID.randomUUID().toString());
            refreshToken.setExpiredAt(LocalDateTime.now().plusDays(REFRESH_TOKEN_DAYS));
            refreshToken.setCreatedAt(LocalDateTime.now());
        }
        else {
            refreshToken = dbRefreshToken;
            if (refreshToken.getExpiredAt().isBefore(LocalDateTime.now())) {
                refreshToken.setRefreshToken(UUID.randomUUID().toString());
                refreshToken.setExpiredAt(LocalDateTime.now().plusDays(REFRESH_TOKEN_DAYS));
                refreshToken.setCreatedAt(LocalDateTime.now());
            }
        }

        return refreshTokenRepository.save(refreshToken);
    }

    @Override
    public RefreshToken verifyRefreshToken(String refreshToken) {
        RefreshToken dbRefreshToken = refreshTokenRepository.findByRefreshToken(refreshToken)
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFound.REFRESH_TOKEN_NOT_FOUND));

        if (dbRefreshToken.getExpiredAt().isBefore(LocalDateTime.now())) {
            throw new UnauthorizedException(UnauthorizedException.Unauthorized.TOKEN_EXPIRED);
        }

        return dbRefreshToken;
    }
}
