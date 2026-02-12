package com.example.auth.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="otp_verification")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OtpVerification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable=false)
    private String phoneNumber;

    @Column(nullable=false)
    private String otpCode;

    @Column(nullable=false)
    private LocalDateTime expiryTime;

    @Column(nullable=false)
    private boolean isUsed;

    @Column(nullable=false)
    private LocalDateTime createdAt;
}




