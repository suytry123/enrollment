package com.university.enrollment.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
@ConfigurationProperties(prefix = "app")
public class AppProperties {
	
    private String jwtSecret;
    private int jwtExpirationMs;
    private boolean exposeMockOtp;
 
//    private String jwtSecret;
//
//    private int jwtExpirationMs = 86400000;
//
//    private boolean exposeMockOtp = true;
}
