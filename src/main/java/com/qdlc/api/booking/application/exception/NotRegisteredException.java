package com.qdlc.api.booking.application.exception;

import com.qdlc.api.shared.error.ApiException;
import org.springframework.http.HttpStatus;

public class NotRegisteredException extends ApiException {
  public NotRegisteredException(Long sessionId, Integer userId) {
    super(
        HttpStatus.NOT_FOUND,
        "User " + userId + " has no active registration for session " + sessionId);
  }
}
