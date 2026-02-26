package com.app.quizone_backend.repository;

import com.app.quizone_backend.entity.Option;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OptionRepository extends JpaRepository<Option, String> {
}
