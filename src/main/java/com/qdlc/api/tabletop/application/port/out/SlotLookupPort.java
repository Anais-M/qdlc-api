package com.qdlc.api.tabletop.application.port.out;

import com.qdlc.api.organisation.domain.Slot;

public interface SlotLookupPort {
  Slot getById(Long slotId);
}
