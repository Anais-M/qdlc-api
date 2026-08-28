package com.qdlc.api.notification.application;

import com.qdlc.api.notification.application.dto.NotificationResponseDto;
import com.qdlc.api.notification.domain.Notification;
import com.qdlc.api.shared.config.CentralMapperConfig;
import org.mapstruct.Mapper;

@Mapper(config = CentralMapperConfig.class)
public interface NotificationMapper {
  NotificationResponseDto toDto(Notification notification);
}
