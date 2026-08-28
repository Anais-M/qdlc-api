package com.qdlc.api.tabletop.domain.exception;

import com.qdlc.api.shared.error.ApiException;
import org.springframework.http.HttpStatus;

/** Thrown when a game violates a domain rule (e.g. minPlayers greater than nbPlayers). */
public class InvalidGameException extends ApiException {
  public InvalidGameException(String message) {
    super(HttpStatus.BAD_REQUEST, message);
  }
}
