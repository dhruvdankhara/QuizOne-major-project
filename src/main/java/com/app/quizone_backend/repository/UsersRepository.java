package com.app.quizone_backend.repository;

import com.app.quizone_backend.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsersRepository extends JpaRepository<Users, String> {
    boolean existsByEmail(String email);

    boolean existsByUserName(String userName);

    Optional<Users> findByEmail(String email);
}
