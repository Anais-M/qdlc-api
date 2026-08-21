package com.qdlc.api.notification.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Notification {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private Integer recipientId;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 40)
  private NotificationType type;

  @Column(nullable = false, length = 500)
  private String message;

  @Builder.Default
  @Column(nullable = false)
  private boolean isRead = false;

  @CreationTimestamp
  @Column(updatable = false)
  private LocalDateTime createdAt;

  public static Notification create(Integer recipientId, NotificationType type, String message) {
    return Notification.builder().recipientId(recipientId).type(type).message(message).build();
  }

  public void markRead() {
    isRead = true;
  }
}
