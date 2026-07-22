package com.qdlc.api.security;

public record LoginResponseDto(String token, long expiresIn) {
}
