package com.example.merchant_service.dto.request;

import com.example.common_lib.enums.Environment;

public record CreateApiKeyRequest(
        Environment environment
) {
}