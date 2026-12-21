package com.example.api_gateway.security;

public class GatewayAuthenticationException extends RuntimeException  {
    public GatewayAuthenticationException(String message) {
        super(message);
    }
}
