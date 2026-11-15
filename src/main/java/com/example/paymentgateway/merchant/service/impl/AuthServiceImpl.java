package com.example.paymentgateway.merchant.service.impl;

import com.example.paymentgateway.common.enums.MerchantStatus;
import com.example.paymentgateway.common.enums.UserRole;
import com.example.paymentgateway.common.exceptions.DuplicateResourceException;
import com.example.paymentgateway.common.exceptions.ResourceNotFoundException;
import com.example.paymentgateway.merchant.dto.request.LoginRequest;
import com.example.paymentgateway.merchant.dto.request.MerchantSignupRequest;
import com.example.paymentgateway.merchant.dto.response.LoginResponse;
import com.example.paymentgateway.merchant.dto.response.MerchantResponse;
import com.example.paymentgateway.merchant.entity.AppUser;
import com.example.paymentgateway.merchant.entity.Merchant;
import com.example.paymentgateway.merchant.mapper.MerchantMapper;
import com.example.paymentgateway.merchant.repository.AppUserRepository;
import com.example.paymentgateway.merchant.repository.MerchantRepository;
import com.example.paymentgateway.merchant.security.JwtUtil;
import com.example.paymentgateway.merchant.service.AuthService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final AppUserRepository appUserRepository;
    private final MerchantRepository merchantRepository;
    private final MerchantMapper merchantMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @Override
    @Transactional
    public MerchantResponse signup(MerchantSignupRequest request) {
        if (merchantRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("DUPLICATE_MERCHANT_EMAIL",
                    "Merchant with email already exists: " + request.email());
        }

        Merchant merchant = merchantMapper.toEntityFromSignUpRequest(request);
        merchant.setStatus(MerchantStatus.PENDING_KYC);
        merchant = merchantRepository.save(merchant);
        //merchant or business owner can also be the app user

//as soon as the merchant is created the app user will also be created,here
        AppUser appUser = AppUser.builder()//in the table of app user,role or app user = customer or owner
                .email(request.email())
                .merchant(merchant)
                .passwordHash(passwordEncoder.encode(request.password()))
                .role(UserRole.OWNER)
                .build();
        appUserRepository.save(appUser);
// ** see the return statement to know what the flow is doing,like here
        return merchantMapper.toResponse(merchant);
    }

    @Override
    public LoginResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password())
        );

        AppUser appUser = appUserRepository.findByEmail(request.email())
                .orElseThrow(() -> new ResourceNotFoundException("User", request.email()));

        String token = jwtUtil.generateAccessToken(request.email(), appUser.getMerchant().getId(), appUser.getRole().toString());

        return new LoginResponse(token);
    }
}
/*Merchant table

id                     business_name         name
1                 Rahul Electronics         Rahul

AppUser table

id               email                   role         merchant_id

101            rahul@gmail.com           OWNER           1

102           priya@gmail.com           CUSTOMER       NULL
*/
