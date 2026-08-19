package com.qdlc.api.exception;

import org.springframework.http.HttpStatus;

public class GameNotFoundException extends ApiException {
  public GameNotFoundException(Long gameId) {
    super(HttpStatus.NOT_FOUND, "Game not found with ID : " + gameId);
  }
}
