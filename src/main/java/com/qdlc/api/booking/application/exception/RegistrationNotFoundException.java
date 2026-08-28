package com.qdlc.api.booking.application.exception;

import com.qdlc.api.shared.error.ApiException;
import org.springframework.http.HttpStatus;

/** Thrown when a registration cannot be found by its id. */
public class RegistrationNotFoundException extends ApiException {
  public RegistrationNotFoundException(Long id) {
    super(HttpStatus.NOT_FOUND, "Registration " + id + " not found");
  }
}
