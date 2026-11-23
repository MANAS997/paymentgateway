package com.example.paymentgateway.common.idempotency;

import java.time.Duration;
import java.util.Optional;

public interface IdempotencyStore {

    String IN_PROGRESS = "__IN_PROGRESS__";


    void store(String key, String stored, Duration completedTtl);

    boolean setIfAbsent(String key, Duration inProgressTtl);

    Optional<String> get(String key);

    void delete(String key);
}
