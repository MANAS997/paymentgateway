package com.example.paymentgateway.Operations.repository;

import com.example.paymentgateway.Operations.entity.SettlementPayment;
import com.example.paymentgateway.Operations.entity.SettlementPaymentId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SettlementPaymentRepository extends JpaRepository<SettlementPayment, SettlementPaymentId> {
}
