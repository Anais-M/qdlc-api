package com.qdlc.api.e2e.auth.dto;

public record LoginResponse(String token, long expiresIn) {
}
