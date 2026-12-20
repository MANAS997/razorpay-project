package com.example.payment_service.gateway.dto;

public sealed interface PaymentResult permits PaymentResult.Pending, PaymentResult.Failure, PaymentResult.Success{
//classes(records) written below will only be allowed to use this payment result interface
    record Pending(String registrationRef) implements PaymentResult{}
    record Failure(String errorCode, String errorDescription) implements PaymentResult{}
    record Success(String bankReference) implements PaymentResult{}

}
