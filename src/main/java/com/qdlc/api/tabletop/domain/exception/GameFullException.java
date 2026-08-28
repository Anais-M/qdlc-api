package com.qdlc.api.tabletop.domain.exception;

import com.qdlc.api.shared.error.ApiException;
import org.springframework.http.HttpStatus;

public class GameFullException extends ApiException {
  public GameFullException(Long gameId) {
    super(HttpStatus.CONFLICT, "Game with ID full : " + gameId);
  }
}
