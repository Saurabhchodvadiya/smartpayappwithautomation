package com.saurabh.SmartPay_BackEnd.services.auth;

import com.saurabh.SmartPay_BackEnd.domain.dtos.auth.LoginRequestDTO;
import com.saurabh.SmartPay_BackEnd.domain.dtos.auth.LoginResponseDTO;

public interface AuthService {
    LoginResponseDTO signIn(LoginRequestDTO loginDto);
}
