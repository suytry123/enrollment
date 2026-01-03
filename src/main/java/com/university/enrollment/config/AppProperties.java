package com.university.enrollment.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
@ConfigurationProperties(prefix = "app")
public class AppProperties {
    /**
     * Secret used to sign JWTs. In production, set a secure 256-bit key (32+ bytes) or Base64-encoded equivalent via environment variable.
     */
    private String jwtSecret;

    /** JWT expiration in milliseconds */
    private int jwtExpirationMs = 86400000;

    /** Whether to expose the mock OTP in responses (dev only) */
    private boolean exposeMockOtp = true;
}
