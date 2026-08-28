package com.qdlc.api.notification.domain;

import com.qdlc.api.shared.error.ApiException;
import org.springframework.http.HttpStatus;

public class NotificationNotFoundException extends ApiException {
  public NotificationNotFoundException(Long id) {
    super(HttpStatus.NOT_FOUND, "Notification not found : " + id);
  }
}
