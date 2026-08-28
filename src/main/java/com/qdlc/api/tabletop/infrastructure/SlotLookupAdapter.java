package com.qdlc.api.tabletop.infrastructure;

import com.qdlc.api.organisation.domain.Slot;
import com.qdlc.api.organisation.domain.SlotRepository;
import com.qdlc.api.tabletop.application.port.out.SlotLookupPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
class SlotLookupAdapter implements SlotLookupPort {

  private final SlotRepository slotRepository;

  @Override
  public Slot getById(Long slotId) {
    return slotRepository.getByIdOrThrow(slotId);
  }
}
