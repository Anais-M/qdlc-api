package com.qdlc.api.domain.dto;

import java.time.LocalDateTime;
import lombok.Builder;

/**
 * DTO returned after a session is created or read.
 *
 * @param id generated identifier of the session
 * @param sessionStartAt date and time at which the session starts
 * @param location where the session takes place
 */
@Builder
public record SessionResponseDto(Long id, LocalDateTime sessionStartAt, String location) {}
