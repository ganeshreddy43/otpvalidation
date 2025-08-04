package com.neotericc.otp.signupcontroller;


import com.neotericc.otp.dto.OtpRequest;
import com.neotericc.otp.service.OtpService;
import com.neotericc.otp.dto.OtpValidationRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class Controller {

    @Autowired
    private OtpService otpService;

    @PostMapping("/request-otp")
    public String requestOtp(@RequestBody OtpRequest request) {

        String otp = otpService.generateOtp(request.getPhoneNumber());
        System.out.println("Generated OTP " + otp);

        return otp;
    }

    @PostMapping("/validate-otp")
    public String validateOtp(@RequestBody OtpValidationRequest request) {
        boolean isValid = otpService.validateOtp(request.getPhoneNumber(), request.getOtp());

        if (isValid) {
            return "otp verified successfully";
        } else {
            return "invalid otp";
        }
    }
}

