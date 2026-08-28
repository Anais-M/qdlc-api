package com.qdlc.api.tabletop.domain.entity;

import com.qdlc.api.organisation.domain.Slot;
import com.qdlc.api.tabletop.domain.SessionStatus;
import com.qdlc.api.tabletop.domain.exception.InvalidSessionException;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(
    uniqueConstraints =
        @UniqueConstraint(
            name = "uq_session_slot_date",
            columnNames = {"slot_id", "session_date"}))
public class Session {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private LocalDateTime sessionStartAt;

  /** Set only for booked (association) sessions; null for free-location sessions. */
  private LocalDate sessionDate;

  /** Free-text place, set only for free-location sessions; null for booked ones. */
  private String location;

  @ManyToOne(optional = false)
  private Game game;

  /** Set only for booked sessions; null for free-location ones. */
  @ManyToOne private Slot slot;

  @Builder.Default
  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 20)
  private SessionStatus status = SessionStatus.PROPOSED;

  @CreationTimestamp
  @Column(updatable = false)
  private LocalDateTime createdAt;

  @UpdateTimestamp private LocalDateTime updatedAt;

  public boolean isConfirmed() {
    return status == SessionStatus.CONFIRMED;
  }

  /** Books a session on an association game by reserving a slot occurrence at the given date. */
  public static Session book(Game game, Slot slot, LocalDate date) {
    if (game.getOrganization() == null) {
      throw new InvalidSessionException(
          "Seule une partie rattachée à une association peut réserver un créneau");
    }
    if (!slot.getGameTable().getOrganization().getId().equals(game.getOrganization().getId())) {
      throw new InvalidSessionException("Le créneau n'appartient pas à l'association de la partie");
    }
    if (game.getNbPlayers() > slot.getGameTable().getMaxPlayers()) {
      throw new InvalidSessionException("La table n'a pas assez de places pour cette partie");
    }
    if (date.getDayOfWeek() != slot.getDayOfWeek()) {
      throw new InvalidSessionException("La date ne correspond pas au jour du créneau");
    }

    LocalDateTime startAt = date.atTime(slot.getStartAt());
    if (!startAt.isAfter(LocalDateTime.now())) {
      throw new InvalidSessionException("La session doit être planifiée dans le futur");
    }

    return Session.builder()
        .game(game)
        .slot(slot)
        .sessionDate(date)
        .sessionStartAt(startAt)
        .status(SessionStatus.PROPOSED)
        .build();
  }

  /** Creates a free-location session (public game only), confirmed by default. */
  public static Session createFree(Game game, LocalDateTime sessionStartAt, String location) {
    if (game.getOrganization() != null) {
      throw new InvalidSessionException(
          "Une partie rattachée à une association doit réserver un créneau");
    }
    if (sessionStartAt.isBefore(LocalDateTime.now())) {
      throw new InvalidSessionException("La session doit être planifiée dans le futur");
    }
    return Session.builder()
        .game(game)
        .sessionStartAt(sessionStartAt)
        .location(location)
        .status(SessionStatus.CONFIRMED)
        .build();
  }

  public void ensureCanRegister(long approvedPlayers) {
    if (sessionStartAt.isBefore(LocalDateTime.now())) {
      throw new InvalidSessionException("Les inscriptions sont closes : la session est passée");
    }
    game.ensureCanRegister(approvedPlayers);
  }

  public void confirm() {
    if (status != SessionStatus.PROPOSED) {
      throw new InvalidSessionException("Seule une séance proposée peut être confirmée");
    }
    status = SessionStatus.CONFIRMED;
  }

  public void cancel() {
    status = SessionStatus.CANCELLED;
  }
}
