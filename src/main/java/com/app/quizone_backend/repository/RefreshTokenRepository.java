package com.app.quizone_backend.repository;

import com.app.quizone_backend.entity.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, String> {
    RefreshToken findByUserId(String userId);

    Optional<RefreshToken> findByRefreshToken(String refreshToken);
}
