package com.example.paymentgateway.merchant.dto.response;

import com.example.paymentgateway.common.enums.Environment;

import java.util.UUID;

public record ApiKeyCreateResponse(
                                   UUID id,
                                   String keyId,
                                   String keySecret,
                                   Environment environment) {
}
