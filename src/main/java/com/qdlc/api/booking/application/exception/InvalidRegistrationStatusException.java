package com.qdlc.api.booking.application.exception;

import com.qdlc.api.booking.domain.enums.RegistrationStatus;
import com.qdlc.api.shared.error.ApiException;
import org.springframework.http.HttpStatus;

public class InvalidRegistrationStatusException extends ApiException {
  public InvalidRegistrationStatusException(Long registrationId, RegistrationStatus status) {
    super(
        HttpStatus.CONFLICT,
        "Registration " + registrationId + " cannot be changed from status " + status);
  }
}
