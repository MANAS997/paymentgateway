package com.example.paymentgateway.merchant.cache;

import com.example.paymentgateway.common.enums.Environment;


import java.time.LocalDateTime;
import java.util.UUID;

public record ApiKeyCacheEntry(

        String keyId,
        String keySecretHash,
        String previousKeySecretHash,
        LocalDateTime gracePeriodExpiresAt,
        UUID merchantId,
        Environment environment,
        boolean enabled
) {
    public boolean isInGracePeriod() {
        return gracePeriodExpiresAt != null && LocalDateTime.now().isBefore(gracePeriodExpiresAt);
    }

}
//this is the class that we'll be storing in our cache entry