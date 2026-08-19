package com.qdlc.api.e2e.session.support;

import com.qdlc.api.e2e.session.dto.SessionRequest;
import java.time.LocalDateTime;

public final class SessionTestData {

  public static final String LOCATION = "Salle A";

  public static SessionRequest futureSession() {
    return new SessionRequest(LocalDateTime.now().plusDays(7).toString(), LOCATION);
  }

  public static SessionRequest pastSession() {
    return new SessionRequest(LocalDateTime.now().minusDays(1).toString(), LOCATION);
  }

  /** Missing start date: violates {@code @NotNull} on the DTO. */
  public static SessionRequest invalidSession() {
    return new SessionRequest(null, LOCATION);
  }
}
