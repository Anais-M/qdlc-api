package com.qdlc.api.exception;

import org.springframework.http.HttpStatus;

public class GameFullException extends ApiException {
  public GameFullException(Long gameId) {
    super(HttpStatus.CONFLICT, "Game with ID full : " + gameId);
  }
}
