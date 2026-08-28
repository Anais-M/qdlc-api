package com.qdlc.api.tabletop.application.dto;

import com.qdlc.api.tabletop.domain.SessionStatus;
import java.time.LocalDateTime;
import lombok.Builder;

/**
 * DTO returned after a session is created or read.
 *
 * @param id generated identifier of the session
 * @param sessionStartAt date and time at which the session starts
 * @param location where the session takes place
 * @param status validation state of the session
 */
@Builder
public record SessionResponseDto(
    Long id, LocalDateTime sessionStartAt, String location, SessionStatus status) {}
