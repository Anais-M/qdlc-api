package com.qdlc.api.tabletop.application.exception;

import com.qdlc.api.shared.error.ApiException;
import org.springframework.http.HttpStatus;

/** Thrown when a session cannot be created because its data violates a business rule. */
public class InvalidSessionException extends ApiException {
  public InvalidSessionException(String message) {
    super(HttpStatus.BAD_REQUEST, message);
  }
}
