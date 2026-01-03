package com.university.enrollment.service.impl;

import java.time.Instant;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

import com.university.enrollment.service.OtpService;

@Service
public class OtpServiceImpl implements OtpService {
    private static final long OTP_TTL_SECONDS = 5 * 60; // 5 minutes
    private final Map<String, OtpEntry> store = new ConcurrentHashMap<>();
    private final Random random = new Random();

    @Override
    public String generateOtp(String phoneNumber) {
        String otp = String.format("%06d", random.nextInt(1_000_000));
        store.put(phoneNumber, new OtpEntry(otp, Instant.now().getEpochSecond() + OTP_TTL_SECONDS));
        // This is a mock service for demo — in real app you'd send SMS here
        return otp;
    }

    @Override
    public boolean verifyOtp(String phoneNumber, String otp) {
        OtpEntry entry = store.get(phoneNumber);
        if (entry == null) {
            return false;
        }
        if (Instant.now().getEpochSecond() > entry.expiresAt) {
            store.remove(phoneNumber);
            return false;
        }
        boolean ok = entry.otp.equals(otp);
        if (ok) {
            store.remove(phoneNumber);
        }
        return ok;
    }

    private static class OtpEntry {
        final String otp;
        final long expiresAt;

        OtpEntry(String otp, long expiresAt) {
            this.otp = otp;
            this.expiresAt = expiresAt;
        }
    }
}