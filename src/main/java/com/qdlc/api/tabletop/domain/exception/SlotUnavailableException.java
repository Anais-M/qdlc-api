package com.qdlc.api.tabletop.domain.exception;

import com.qdlc.api.shared.error.ApiException;
import java.time.LocalDate;
import org.springframework.http.HttpStatus;

/** Thrown when a slot is already booked by another session on the requested date. */
public class SlotUnavailableException extends ApiException {
  public SlotUnavailableException(Long slotId, LocalDate date) {
    super(HttpStatus.CONFLICT, "Le créneau " + slotId + " est déjà réservé le " + date);
  }
}
