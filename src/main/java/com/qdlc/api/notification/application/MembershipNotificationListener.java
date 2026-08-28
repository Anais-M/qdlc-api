package com.qdlc.api.notification.application;

import com.qdlc.api.notification.domain.NotificationType;
import com.qdlc.api.organisation.application.event.MembershipApprovedEvent;
import com.qdlc.api.organisation.application.event.MembershipRejectedEvent;
import com.qdlc.api.organisation.application.event.MembershipRevokedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
public class MembershipNotificationListener {
  private final NotificationService notificationService;

  @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
  public void onMembershipApproved(MembershipApprovedEvent event) {
    notificationService.notify(
        event.recipientId(),
        NotificationType.MEMBERSHIP_APPROVED,
        "Votre demande d'adhésion à l'association "
            + event.organizationName()
            + " a été approuvée.");
  }

  @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
  public void onMembershipRejected(MembershipRejectedEvent event) {
    notificationService.notify(
        event.recipientId(),
        NotificationType.MEMBERSHIP_REJECTED,
        "Votre demande d'adhésion à l'association " + event.organizationName() + " a été refusée.");
  }

  @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
  public void onMembershipRevoked(MembershipRevokedEvent event) {
    notificationService.notify(
        event.recipientId(),
        NotificationType.MEMBERSHIP_REVOKED,
        "Votre adhésion à l'association " + event.organizationName() + " a été retirée.");
  }
}
