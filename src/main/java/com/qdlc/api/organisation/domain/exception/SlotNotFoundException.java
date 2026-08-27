package com.qdlc.api.organisation.domain.exception;

import com.qdlc.api.shared.error.ApiException;
import org.springframework.http.HttpStatus;

/** Thrown when a slot cannot be found by its id. */
public class SlotNotFoundException extends ApiException {
  public SlotNotFoundException(Long id) {
    super(HttpStatus.NOT_FOUND, "Slot " + id + " not found");
  }
}
