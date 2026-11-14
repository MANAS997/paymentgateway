package com.example.paymentgateway.payment.Service;

import com.example.paymentgateway.payment.dto.request.CreateOrderRequest;
import com.example.paymentgateway.payment.dto.response.OrderResponse;
import jakarta.validation.Valid;

import java.util.UUID;

public interface OrderService{
    OrderResponse create(UUID merchantId, CreateOrderRequest request);
}
