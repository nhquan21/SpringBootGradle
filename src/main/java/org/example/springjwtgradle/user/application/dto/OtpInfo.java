package org.example.springjwtgradle.user.application.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class OtpInfo {
    private String otp;
    private long createdAt;
    public OtpInfo(String otp) {
        this.otp = otp;
        this.createdAt = System.currentTimeMillis();
    }
    public boolean isExpired() {
        return System.currentTimeMillis() - createdAt > 1 * 60 * 1000;
    }
}
