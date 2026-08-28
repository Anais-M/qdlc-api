package com.qdlc.api.organisation.domain;

import jakarta.persistence.*;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Slot {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String name;

  @Column(nullable = false)
  private LocalTime startAt;

  @Column(nullable = false)
  private LocalTime endAt;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 10)
  private DayOfWeek dayOfWeek;

  @ManyToOne
  @JoinColumn(nullable = false)
  private GameTable gameTable;

  @CreationTimestamp
  @Column(updatable = false)
  private LocalDateTime createdAt;

  @UpdateTimestamp private LocalDateTime updatedAt;
}
