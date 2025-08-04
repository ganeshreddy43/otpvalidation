package com.neotericc.otp.service;


import com.neotericc.otp.entity.OtpEntity;
import com.neotericc.otp.repository.OtpRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Slf4j
@Service

public class OtpService {

    private final OtpRepository otpRepository;
    private static final int OTP_LENGTH = 6;
    private static final int OTP_EXPIRY_MINUTES = 5;

    public OtpService(OtpRepository otpRepository) {
        this.otpRepository = otpRepository;
    }

    public String generateOtp(String phoneNumber) {
        String otp = generateRandomOtp();
        LocalDateTime expiryTime = LocalDateTime.now().plusMinutes(OTP_EXPIRY_MINUTES);

        OtpEntity otpEntity = new OtpEntity(phoneNumber, otp, expiryTime);
        otpRepository.save(otpEntity);

        log.info("Generated OTP for user {}: {}", phoneNumber, otp);
        return otp;
    }

    public boolean validateOtp(String phoneNumber, String otp) {
        Optional<OtpEntity> optionalOtp = otpRepository.findByPhoneNumber(phoneNumber);

        if (optionalOtp.isEmpty()) return false;

        OtpEntity otpEntity = optionalOtp.get();
        boolean isValid = otpEntity.getOtp().equals(otp) &&
                LocalDateTime.now().isBefore(otpEntity.getExpiryTime());


        return isValid;
    }

    private String generateRandomOtp() {
        Random random = new Random();
        StringBuilder otp = new StringBuilder();

        for (int i = 0; i < OTP_LENGTH; i++) {
            otp.append(random.nextInt(10));
        }

        return otp.toString();
    }
}