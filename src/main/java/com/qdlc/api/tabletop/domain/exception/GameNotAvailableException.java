package com.qdlc.api.tabletop.domain.exception;

import com.qdlc.api.shared.error.ApiException;
import org.springframework.http.HttpStatus;

public class GameNotAvailableException extends ApiException {
  public GameNotAvailableException(Long gameId) {
    super(HttpStatus.CONFLICT, "Game with ID not available for registration : " + gameId);
  }
}
