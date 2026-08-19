package com.qdlc.api.exception;

public class NotRegisteredException extends RuntimeException {
  public NotRegisteredException(Long gameId, Integer userId) {
    super("User " + userId + " has no active registration for game " + gameId);
  }
}
