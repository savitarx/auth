package com.example.auth.service;


import com.example.auth.entity.DeviceSession;
import com.example.auth.entity.User;
import com.example.auth.repository.DeviceSessionRepository;
import com.example.auth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final DeviceSessionRepository deviceSessionRepository;
    private final JwtService jwtService;
    private final OtpService otpService;

    public String sendOtp(String phone){
       return otpService.generateOtp(phone);
    }

    public String verifyOtp(String phone,String otp,String deviceId)
    {
        otpService.validateOtp(phone, otp);

        User user = userRepository.findByPhoneNumber(phone)
                .orElseGet(()->{
                    User newUser=new User();
                    newUser.setPhoneNumber(phone);
                    newUser.setVerified(true);
                    newUser.setCreatedAt(LocalDateTime.now());
                    return userRepository.save(newUser);

                });

        deviceSessionRepository.findByUserIdAndActiveTrue(user.getId())
                .ifPresent(oldSession->{
                    oldSession.setActive(false);
                    deviceSessionRepository.save(oldSession);
                });

        DeviceSession newSession = new DeviceSession();
        newSession.setUserId(user.getId());
        newSession.setDeviceId(deviceId);
        newSession.setActive(true);
        newSession.setLoginTime(LocalDateTime.now());
        deviceSessionRepository.save(newSession);

        return jwtService.generateToken(user.getId(),phone,deviceId);
    }


}
