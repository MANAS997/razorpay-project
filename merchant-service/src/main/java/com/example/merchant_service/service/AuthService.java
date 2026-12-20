package com.example.merchant_service.service;

import com.example.merchant_service.dto.request.LoginRequest;
import com.example.merchant_service.dto.request.MerchantSignupRequest;
import com.example.merchant_service.dto.response.LoginResponse;
import com.example.merchant_service.dto.response.MerchantResponse;

public interface AuthService {
    MerchantResponse signup(MerchantSignupRequest request);
    LoginResponse login(LoginRequest request);
}
