package com.qdlc.api.notification.application;

import com.qdlc.api.notification.domain.NotificationType;
import com.qdlc.api.organisation.application.event.OrganizationApprovedEvent;
import com.qdlc.api.organisation.application.event.OrganizationRejectedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
public class OrganizationNotificationListener {
  private final NotificationService notificationService;

  @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
  public void onOrganizationApproved(OrganizationApprovedEvent event) {
    notificationService.notify(
        event.recipientId(),
        NotificationType.ORGANIZATION_APPROVED,
        "Votre association " + event.organizationName() + " a été approuvée.");
  }

  @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
  public void onOrganizationRejected(OrganizationRejectedEvent event) {
    notificationService.notify(
            event.recipientId(),
            NotificationType.ORGANIZATION_REJECTED,
            "Votre association " + event.organizationName() + "  n'a pas été approuvée.");
  }
}
