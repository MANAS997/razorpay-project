package com.example.payment_service.dto.request;

import com.example.common_lib.entity.Money;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.Map;

public record CreateOrderRequest(
        @NotNull(message = "Amount is required")
                                 Money amount,

                                                  @Size(max = 100)
                                 String receipt, // order-id (known to merchant)

                                                  Map<String, Object> notes,

                                                  LocalDateTime expiresAt,

                                                  @Valid
                                 CustomerDetails customer
) {
    public record CustomerDetails(
            @Size(max = 200)
            String name,

            @Email
            @Size(max = 200)
            String email,

            @Size(max = 20)
            String phone
    ) {}
}

//records are immutable and there value cannot be changed after being set by constructor , they provide concise code