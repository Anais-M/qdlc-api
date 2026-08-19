package com.qdlc.api.exception;

import org.springframework.http.HttpStatus;

public class GameNotAvailableException extends ApiException {
  public GameNotAvailableException(Long gameId) {
    super(HttpStatus.CONFLICT, "Game with ID not available for registration : " + gameId);
  }
}
