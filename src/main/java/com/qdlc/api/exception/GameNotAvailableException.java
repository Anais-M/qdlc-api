package com.qdlc.api.exception;

public class GameNotAvailableException extends RuntimeException {
  public GameNotAvailableException(Long gameId) {
    super("Game with ID not available for registration : " + gameId);
  }
}
