package com.qdlc.api.exception;

import org.springframework.http.HttpStatus;

public class AlreadyRegisteredException extends ApiException {
  public AlreadyRegisteredException(Long gameId, Integer userId) {
    super(HttpStatus.CONFLICT, "User " + userId + " is already registered for game " + gameId);
  }
}
