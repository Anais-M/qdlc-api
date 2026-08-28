package com.qdlc.api.tabletop.domain.exception;

import com.qdlc.api.shared.error.ApiException;
import org.springframework.http.HttpStatus;

/** Thrown when a session cannot be found by its id. */
public class SessionNotFoundException extends ApiException {
  public SessionNotFoundException(Long id) {
    super(HttpStatus.NOT_FOUND, "Session " + id + " not found");
  }
}
