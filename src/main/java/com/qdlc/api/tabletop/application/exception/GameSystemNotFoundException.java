package com.qdlc.api.tabletop.application.exception;

import com.qdlc.api.shared.error.ApiException;
import org.springframework.http.HttpStatus;

public class GameSystemNotFoundException extends ApiException {
  public GameSystemNotFoundException(Long gameId) {
    super(HttpStatus.NOT_FOUND, "Game system not found with ID : " + gameId);
  }
}
