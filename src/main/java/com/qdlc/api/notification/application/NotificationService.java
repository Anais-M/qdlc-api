package com.qdlc.api.notification.application;

import com.qdlc.api.notification.application.dto.NotificationResponseDto;
import com.qdlc.api.notification.domain.Notification;
import com.qdlc.api.notification.domain.NotificationRepository;
import com.qdlc.api.notification.domain.NotificationType;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

@Service
@RequiredArgsConstructor
public class NotificationService {

  private final NotificationRepository notificationRepository;
  private final NotificationMapper notificationMapper;
  private final NotificationSseService notificationSseService;

  // @INFO : Appelé depuis un listener AFTER_COMMIT : la transaction source est déjà commitée, donc
  // rejoindre (REQUIRED) écrirait dans une transaction morte, l'insert serait perdu. REQUIRES_NEW
  // ouvre une
  // transaction neuve et indépendante pour persister la notification.
  @Transactional(propagation = Propagation.REQUIRES_NEW)
  public void notify(Integer recipientId, NotificationType type, String message) {
    Notification saved =
        notificationRepository.save(Notification.create(recipientId, type, message));
    NotificationResponseDto dto = notificationMapper.toDto(saved);

    // Push AFTER this transaction commits: the notification is durable, and the network I/O of the
    // SSE send happens outside the DB transaction.
    TransactionSynchronizationManager.registerSynchronization(
        new TransactionSynchronization() {
          @Override
          public void afterCommit() {
            notificationSseService.push(recipientId, dto);
          }
        });
  }

  public PagedModel<NotificationResponseDto> listForUser(Integer userId, Pageable pageable) {
    return new PagedModel<>(
        notificationRepository.findByRecipientId(userId, pageable).map(notificationMapper::toDto));
  }

  @Transactional
  public void markRead(Long id, Integer userId) {
    Notification notification = notificationRepository.getByIdOrThrow(id);
    if (!notification.getRecipientId().equals(userId)) {
      throw new AccessDeniedException("Not your notification");
    }
    notification.markRead();
    notificationRepository.save(notification);
  }
}
