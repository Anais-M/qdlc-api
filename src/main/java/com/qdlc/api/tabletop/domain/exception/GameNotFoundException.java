package com.qdlc.api.tabletop.domain.exception;

import com.qdlc.api.shared.error.ApiException;
import org.springframework.http.HttpStatus;

public class GameNotFoundException extends ApiException {
  public GameNotFoundException(Long gameId) {
    super(HttpStatus.NOT_FOUND, "Game not found with ID : " + gameId);
  }
}
