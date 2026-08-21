package com.qdlc.api.notification.domain;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
  default Notification getByIdOrThrow(Long id) {
    return findById(id).orElseThrow(() -> new NotificationNotFoundException(id));
  }

  Page<Notification> findByRecipientId(Integer recipientId, Pageable pageable);
}
