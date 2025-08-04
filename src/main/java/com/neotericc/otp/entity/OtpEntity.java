package com.neotericc.otp.entity;


import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
    @Table(name = "otp_data")
    public class OtpEntity {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String phoneNumber;
        private String otp;
        private LocalDateTime expiryTime;

        public OtpEntity() {}

        public OtpEntity(String phoneNumber, String otp, LocalDateTime expiryTime) {
            this.phoneNumber = phoneNumber;
            this.otp = otp;
            this.expiryTime = expiryTime;
        }

        public Long getId() { return id; }

        public String getPhoneNumber() { return phoneNumber; }

        public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

        public String getOtp() { return otp; }

        public void setOtp(String otp) { this.otp = otp; }

        public LocalDateTime getExpiryTime() { return expiryTime; }

        public void setExpiryTime(LocalDateTime expiryTime) { this.expiryTime = expiryTime; }
    }

