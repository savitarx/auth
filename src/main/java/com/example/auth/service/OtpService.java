package com.example.auth.service;


import com.example.auth.entity.OtpVerification;
import com.example.auth.repository.OtpRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class OtpService {
    private final OtpRepository otpRepository;
    public String generateOtp(String phoneNumber){
        String otp = String.valueOf(new Random().nextInt(900000) + 100000);
        OtpVerification otpVerification = new OtpVerification();
        otpVerification.setPhoneNumber(phoneNumber);
        otpVerification.setOtpCode(otp);
        otpVerification.setExpiryTime(LocalDateTime.now().plusMinutes(5));
        otpVerification.setUsed(false);
        otpVerification.setCreatedAt(LocalDateTime.now());

        otpRepository.save(otpVerification);
        System.out.println("OTP for "+phoneNumber+" is "+otp);

        return otp;
    }

    public boolean validateOtp(String phone,String otp){
        OtpVerification record = otpRepository
                .findTopByPhoneNumberOrderByCreatedAtDesc(phone)
                .orElseThrow(()->new RuntimeException("OTP not found"));

        if(record.isUsed())
            throw new RuntimeException("OTP already used");
        if(record.getExpiryTime().isBefore(LocalDateTime.now())) throw  new RuntimeException("OTP expired");
        if(!record.getOtpCode().equals(otp))throw new RuntimeException("Invalid OTP");

        record.setUsed(true);
        otpRepository.save(record);
        return true;
    }

}
