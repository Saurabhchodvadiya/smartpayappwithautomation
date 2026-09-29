package com.saurabh.SmartPay_BackEnd.repositories.auth;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.saurabh.SmartPay_BackEnd.Utility.EventType;
import com.saurabh.SmartPay_BackEnd.domain.entities.auth.Otp;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface OtpRepository extends JpaRepository<Otp, UUID> {
    Optional<Otp> findByEmailAndOtpType(String email, EventType otpType);

}
