package com.example.merchant_service.dto.response;



import com.example.common_lib.enums.BusinessType;
import com.example.common_lib.enums.MerchantStatus;

import java.util.UUID;

public record MerchantResponse(
        UUID id,
        String name,
        String email,
        String businessName,
        BusinessType businessType,
        MerchantStatus merchantStatus
) {
}