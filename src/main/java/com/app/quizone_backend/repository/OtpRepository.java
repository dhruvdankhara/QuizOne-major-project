package com.app.quizone_backend.repository;

import com.app.quizone_backend.entity.Otp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OtpRepository extends JpaRepository<Otp, String> {
    Otp findByEmail(String email);
}
