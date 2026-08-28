package com.qdlc.api.booking.domain;

import com.qdlc.api.booking.application.exception.AlreadyActiveRegistrationException;
import com.qdlc.api.booking.application.exception.InvalidRegistrationStatusException;
import com.qdlc.api.booking.domain.enums.RegistrationStatus;
import com.qdlc.api.identity.domain.User;
import com.qdlc.api.tabletop.domain.entity.Session;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Registration {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne
  @JoinColumn(nullable = false)
  private User player;

  @ManyToOne
  @JoinColumn(nullable = false)
  private Session session;

  @Enumerated(EnumType.STRING)
  @Builder.Default
  @Column(nullable = false, length = 20)
  private RegistrationStatus status = RegistrationStatus.PENDING;

  @CreationTimestamp
  @Column(updatable = false)
  private LocalDateTime createdAt;

  @UpdateTimestamp private LocalDateTime updatedAt;

  public void cancel() {
    this.status = RegistrationStatus.CANCELLED;
  }

  public static Registration create(User player, Session session) {
    return Registration.builder()
        .player(player)
        .session(session)
        .status(RegistrationStatus.PENDING)
        .build();
  }

  public boolean isActive() {
    return status.isActive();
  }

  public void reopen() {
    if (isActive()) {
      throw new AlreadyActiveRegistrationException(session.getId(), player.getId());
    }
    this.status = RegistrationStatus.PENDING;
  }

  public void approve() {
    if (status != RegistrationStatus.PENDING) {
      throw new InvalidRegistrationStatusException(id, status);
    }
    status = RegistrationStatus.APPROVED;
  }

  public void reject() {
    if (status != RegistrationStatus.PENDING) {
      throw new InvalidRegistrationStatusException(id, status);
    }
    status = RegistrationStatus.REJECTED;
  }
}
