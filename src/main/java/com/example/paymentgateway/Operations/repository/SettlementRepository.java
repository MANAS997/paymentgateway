package com.example.paymentgateway.Operations.repository;

import com.example.paymentgateway.Operations.entity.Settlement;
import com.example.paymentgateway.common.enums.SettlementStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SettlementRepository extends JpaRepository<Settlement, UUID> {
    List<Settlement> findByStatus(SettlementStatus settlementStatus);
}
