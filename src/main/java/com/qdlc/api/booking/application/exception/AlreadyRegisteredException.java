package com.qdlc.api.booking.application.exception;

import com.qdlc.api.shared.error.ApiException;
import org.springframework.http.HttpStatus;

public class AlreadyRegisteredException extends ApiException {
  public AlreadyRegisteredException(Long sessionId, Integer userId) {
    super(
        HttpStatus.CONFLICT, "User " + userId + " is already registered for session " + sessionId);
  }
}
