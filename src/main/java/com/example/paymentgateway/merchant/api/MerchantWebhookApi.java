package com.example.paymentgateway.merchant.api;

import com.example.paymentgateway.common.dto.WebhookTarget;

import java.util.List;
import java.util.UUID;

public interface  MerchantWebhookApi {

    List<WebhookTarget> getActiveConfigsForEvent(UUID merchantId, String eventType);

}
