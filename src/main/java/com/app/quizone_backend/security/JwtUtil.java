package com.app.quizone_backend.security;

import com.app.quizone_backend.entity.Users;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@Service
public class JwtUtil {
    private static final SecretKey SECRET_KEY = Keys.hmacShaKeyFor("H9s#A2fP!x7KqZ3r@M6VbT8NwE5D$LJ0C".getBytes());

    public String generateToken(Users user){
        Instant now = Instant.now();

        return Jwts.builder()
                .subject(user.getUserId())
                .claim("username", user.getUserName())
                .claim("role", user.getUsersRole().getRole().getRoleName())
                .claim("email", user.getEmail())
                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plus(1, ChronoUnit.DAYS)))
                .signWith(SECRET_KEY, Jwts.SIG.HS256)
                .compact();
    }

    public String extractUserId(String token){
        return Jwts.parser()
                .verifyWith(SECRET_KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    public boolean isTokenValid(String token, UserDetails userDetails){
        String email = extractUserId(token);
        return email.equals(userDetails.getUsername());
    }

    public Claims extractAllClaims(String token){
        return Jwts.parser()
                .verifyWith(SECRET_KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String extractEmail(String token){
        return extractAllClaims(token).get("email", String.class);
    }

    public String extractRole(String token){
        return extractAllClaims(token).get("role", String.class);
    }

    public String extractUsername(String token){
        return extractAllClaims(token).get("username", String.class);
    }
}
