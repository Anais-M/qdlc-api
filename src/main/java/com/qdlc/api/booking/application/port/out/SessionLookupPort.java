package com.qdlc.api.booking.application.port.out;

import com.qdlc.api.tabletop.domain.entity.Session;

public interface SessionLookupPort {
  Session getById(Long sessionId);
}
