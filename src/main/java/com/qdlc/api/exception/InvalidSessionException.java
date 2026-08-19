package com.qdlc.api.exception;

/** Thrown when a session cannot be created because its data violates a business rule. */
public class InvalidSessionException extends RuntimeException {
  public InvalidSessionException(String message) {
    super(message);
  }
}
