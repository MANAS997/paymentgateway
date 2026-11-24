package com.example.paymentgateway.Operations.repository;

import com.example.paymentgateway.Operations.entity.WebhookEvent;
import com.example.paymentgateway.common.enums.WebhookEventStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface WebhookEventRepository extends JpaRepository<WebhookEvent, UUID> {

    List<WebhookEvent> findByStatusAndNextRetryAtBefore(WebhookEventStatus webhookEventStatus, LocalDateTime now);
}
