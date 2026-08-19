package com.qdlc.api.exception;

public class GameSystemNotFoundException extends RuntimeException {
  public GameSystemNotFoundException(Long gameId) {
    super("Game system not found with ID : " + gameId);
  }
}
