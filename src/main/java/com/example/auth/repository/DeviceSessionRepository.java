package com.example.auth.repository;

import com.example.auth.entity.DeviceSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface DeviceSessionRepository extends JpaRepository<DeviceSession,Long> {
    Optional<DeviceSession> findByUserIdAndActiveTrue(Long userId);
}
