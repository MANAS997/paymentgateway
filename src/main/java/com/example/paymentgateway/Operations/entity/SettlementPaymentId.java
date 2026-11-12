package com.example.paymentgateway.Operations.entity;

import jakarta.persistence.Embeddable;

import java.util.UUID;

@Embeddable//this class attributes can be used in other class
public class SettlementPaymentId {

    private UUID settlementId;

    private UUID paymentId;
}
