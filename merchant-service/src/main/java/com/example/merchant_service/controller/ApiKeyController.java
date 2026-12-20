package com.example.merchant_service.controller;

import com.example.common_lib.context.MerchantContext;
import com.example.merchant_service.dto.request.CreateApiKeyRequest;
import com.example.merchant_service.dto.response.ApiKeyCreateResponse;
import com.example.merchant_service.dto.response.ApiKeyResponse;

import com.example.merchant_service.service.ApiKeyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/merchants/api-keys")//after adding merchant context don't need to hardcode the merchantid
@RequiredArgsConstructor
public class ApiKeyController {

    private final ApiKeyService apiKeyService;
    private final MerchantContext merchantContext;

//since we are not hardcoding the merchant_id we'll don't need to pass the merchant context as pathvariable

    @PostMapping
    public ResponseEntity<ApiKeyCreateResponse> create(
                                                       @Valid @RequestBody CreateApiKeyRequest request) {
        //@valid to validate the fields according to constraints in the record
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(apiKeyService.create(merchantContext.getMerchantId(), request));
    }

    @GetMapping
    public ResponseEntity<List<ApiKeyResponse>> listByMerchant() {
        return ResponseEntity.ok(apiKeyService.listByMerchant(merchantContext.getMerchantId()));
    }

    @DeleteMapping("/keyId")
    public ResponseEntity<Void> revoke( @PathVariable UUID keyId) {
        apiKeyService.revoke(merchantContext.getMerchantId(), keyId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{keyId}/rotate")
    public ResponseEntity<ApiKeyCreateResponse> rotateKey( @PathVariable UUID keyId) {
        return ResponseEntity.ok(apiKeyService.rotate(merchantContext.getMerchantId(), keyId));
    }

}