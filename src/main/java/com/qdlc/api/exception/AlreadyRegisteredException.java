package com.qdlc.api.exception;

public class AlreadyRegisteredException extends RuntimeException {
  public AlreadyRegisteredException(Long gameId, Integer userId) {
    super("User " + userId + " is already registered for game " + gameId);
  }
}
