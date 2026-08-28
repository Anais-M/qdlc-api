package com.qdlc.api.tabletop.domain.exception;

import com.qdlc.api.shared.error.ApiException;
import org.springframework.http.HttpStatus;

/** Thrown when a session no longer accepts registrations (e.g. it is already past). */
public class RegistrationClosedException extends ApiException {
  public RegistrationClosedException(Long sessionId) {
    super(HttpStatus.CONFLICT, "Les inscriptions sont closes pour la séance " + sessionId);
  }
}
