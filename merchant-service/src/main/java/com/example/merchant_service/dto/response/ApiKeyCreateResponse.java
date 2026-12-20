package com.example.merchant_service.dto.response;


import com.example.common_lib.enums.Environment;

import java.util.UUID;

public record ApiKeyCreateResponse(
                                   UUID id,
                                   String keyId,
                                   String keySecret,
                                   Environment environment) {
}
