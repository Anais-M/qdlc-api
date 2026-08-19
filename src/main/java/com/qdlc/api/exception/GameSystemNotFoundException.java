package com.qdlc.api.exception;

import org.springframework.http.HttpStatus;

public class GameSystemNotFoundException extends ApiException {
  public GameSystemNotFoundException(Long gameId) {
    super(HttpStatus.NOT_FOUND, "Game system not found with ID : " + gameId);
  }
}
