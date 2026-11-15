package com.example.paymentgateway.merchant.service;

import com.example.paymentgateway.merchant.dto.request.LoginRequest;
import com.example.paymentgateway.merchant.dto.request.MerchantSignupRequest;
import com.example.paymentgateway.merchant.dto.response.LoginResponse;
import com.example.paymentgateway.merchant.dto.response.MerchantResponse;

public interface AuthService {
    MerchantResponse signup(MerchantSignupRequest request);
    LoginResponse login(LoginRequest request);
}
