package org.example.springjwtgradle.infrastructure.config;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
@RequiredArgsConstructor
public class EmailConfig {
    private final JavaMailSender mailSender;

    public String generateOtp() {
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000);
        return String.valueOf(otp);
    }

    public String sendOtpEmail(String email) {
        String otp = generateOtp();
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("quantu212004@gmail.com");
        message.setTo(email);
        message.setSubject("Mã OTP xác thực đăng nhập");
        message.setText("Mã OTP của bạn là: "+ otp + "\nOTP có hiệu lực trong 1 phút");

        mailSender.send(message);
        return otp;
    }
}
