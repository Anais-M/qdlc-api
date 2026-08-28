package com.qdlc.api.identity.application;

import com.qdlc.api.shared.error.ApiException;
import org.springframework.http.HttpStatus;

public class UserAlreadyExistsException extends ApiException {
  public UserAlreadyExistsException(String message) {
    super(HttpStatus.CONFLICT, message);
  }
}
