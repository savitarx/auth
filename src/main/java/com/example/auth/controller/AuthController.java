package com.example.auth.controller;


import com.example.auth.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/send-otp")
    public String sendOtp(@RequestParam String phone)
    {
        return authService.sendOtp(phone);

    }

    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestParam String phone,@RequestParam String otp,@RequestParam String deviceId){

        return authService.verifyOtp(phone,otp,deviceId);
    }
}
