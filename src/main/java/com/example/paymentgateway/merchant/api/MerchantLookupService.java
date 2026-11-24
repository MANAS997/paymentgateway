package com.example.paymentgateway.merchant.api;

import com.example.paymentgateway.common.dto.SettlementBankDetails;
import com.example.paymentgateway.common.dto.WebhookTarget;

import java.util.List;
import java.util.UUID;

public interface  MerchantLookupService{

    List<WebhookTarget> getActiveConfigsForEvent(UUID merchantId, String eventType);

    List<UUID> listActiveMerchantIds();

    SettlementBankDetails getSettlementBankDetails(UUID merchantId);


}
