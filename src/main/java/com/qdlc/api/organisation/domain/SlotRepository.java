package com.qdlc.api.organisation.domain;

import com.qdlc.api.organisation.domain.exception.SlotNotFoundException;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SlotRepository extends JpaRepository<Slot, Long> {

  /** Loads a slot by id or throws {@link SlotNotFoundException}. */
  default Slot getByIdOrThrow(Long id) {
    return findById(id).orElseThrow(() -> new SlotNotFoundException(id));
  }
}
