package com.qdlc.api.notification.application.dto;

import com.qdlc.api.notification.domain.NotificationType;
import java.time.LocalDateTime;

public record NotificationResponseDto(
    Long id, NotificationType type, String message, boolean read, LocalDateTime createdAt) {}
