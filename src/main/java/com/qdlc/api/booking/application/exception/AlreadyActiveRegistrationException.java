package com.qdlc.api.booking.application.exception;

import com.qdlc.api.shared.error.ApiException;
import org.springframework.http.HttpStatus;

public class AlreadyActiveRegistrationException extends ApiException {
  public AlreadyActiveRegistrationException(Long sessionId, Integer userId) {
    super(
        HttpStatus.CONFLICT,
        "Registration for user " + userId + " on session " + sessionId + " is already active");
  }
}
