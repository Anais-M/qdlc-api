package com.qdlc.api.exception;

public class GameFullException extends RuntimeException {
  public GameFullException(Long gameId) {
    super("Game with ID full : " + gameId);
  }
}
