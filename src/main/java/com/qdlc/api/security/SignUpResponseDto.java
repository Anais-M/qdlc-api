package com.qdlc.api.security;

public record SignUpResponseDto(String token, long expiresIn) {
}
