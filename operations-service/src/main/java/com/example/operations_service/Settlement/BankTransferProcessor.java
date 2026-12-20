package com.example.operations_service.Settlement;

import com.example.operations_service.Settlement.dto.BankTransferResult;
import com.example.common_lib.entity.Money;

import java.util.UUID;

public interface BankTransferProcessor {

    BankTransferResult initiate(UUID settlementId, UUID merchantId, Money amount,
                                String bankAccount, String ifsc);
}
