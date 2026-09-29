package com.saurabh.SmartPay_BackEnd.services.auth;

import java.util.Optional;

import org.springframework.http.HttpStatus;

import com.saurabh.SmartPay_BackEnd.Utility.EventType;
import com.saurabh.SmartPay_BackEnd.domain.dtos.auth.OtpDTO;
import com.saurabh.SmartPay_BackEnd.domain.entities.auth.Otp;

import jakarta.servlet.http.HttpServletRequest;

public interface OtpService {

	Optional<Otp> findByEmailAndOtpType(String email, EventType otpType);

	Optional<Otp> findBrequestOtpyEmailAndOtpType(String email, EventType otpType);

	Otp save(Otp otp);

	HttpStatus requestOtp(String email, EventType type, HttpServletRequest httpRequest);

	Otp verifyOtp(OtpDTO payload, HttpServletRequest httpRequest);

}
