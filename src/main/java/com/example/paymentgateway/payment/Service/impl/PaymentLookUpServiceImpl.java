package com.example.paymentgateway.payment.Service.impl;

import com.example.paymentgateway.common.enums.PaymentStatus;
import com.example.paymentgateway.payment.api.PaymentLookupService;
import com.example.paymentgateway.payment.entity.Payment;
import com.example.paymentgateway.payment.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
@Service
@Slf4j
@RequiredArgsConstructor
public class  PaymentLookUpServiceImpl implements PaymentLookupService {

    private final PaymentRepository paymentRepository;

    @Override
    public List<Payment> findUnsettledCapturedPayments(UUID merchantId) {
        return paymentRepository.findByMerchantIdAndStatusForUpdate(merchantId, PaymentStatus.CAPTURED);
    }
}
