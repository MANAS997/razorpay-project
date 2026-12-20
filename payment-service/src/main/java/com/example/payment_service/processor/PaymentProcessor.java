package com.example.payment_service.processor;

import com.example.common_lib.dto.PaymentProcessorRequest;
import com.example.common_lib.dto.PaymentProcessorResponse;

public interface PaymentProcessor {

    PaymentProcessorResponse charge(PaymentProcessorRequest request);

}
