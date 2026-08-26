package com.qdlc.api.booking.application.exception;

import com.qdlc.api.shared.error.ApiException;
import org.springframework.http.HttpStatus;

public class AlreadyActiveRegistrationException extends ApiException {
  public AlreadyActiveRegistrationException(Long gameId, Integer userId) {
    super(
        HttpStatus.CONFLICT,
        "Registration for user " + userId + " on game " + gameId + " is already active");
  }
}
