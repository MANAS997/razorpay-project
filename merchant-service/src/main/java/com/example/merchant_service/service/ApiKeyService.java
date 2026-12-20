package com.example.merchant_service.service;

import com.example.merchant_service.dto.request.CreateApiKeyRequest;
import com.example.merchant_service.dto.response.ApiKeyCreateResponse;
import com.example.merchant_service.dto.response.ApiKeyResponse;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.UUID;

public interface ApiKeyService {
    ApiKeyCreateResponse create(UUID merchantId, CreateApiKeyRequest request);
    List<ApiKeyResponse> listByMerchant(UUID merchantId);

    void revoke(UUID merchantId, UUID keyId);

    @Nullable ApiKeyCreateResponse rotate(UUID merchantId, UUID keyId);
    //nullable means that method may return null
}
