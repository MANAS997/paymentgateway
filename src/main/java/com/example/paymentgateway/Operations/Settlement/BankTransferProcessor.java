package com.example.paymentgateway.Operations.Settlement;

import com.example.paymentgateway.Operations.Settlement.dto.BankTransferResult;
import com.example.paymentgateway.common.entity.Money;

import java.util.UUID;

public interface BankTransferProcessor {

    BankTransferResult initiate(UUID settlementId, UUID merchantId, Money amount,
                                String bankAccount, String ifsc);
}
