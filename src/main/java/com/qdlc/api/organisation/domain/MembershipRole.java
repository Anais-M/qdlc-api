package com.qdlc.api.organisation.domain;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.organisation.domain.enums.OrganizationRole;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

/** A single role held by a {@link Membership}. */
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class MembershipRole {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(nullable = false)
  private Membership membership;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 20)
  private OrganizationRole role;

  @CreationTimestamp
  @Column(updatable = false)
  private LocalDateTime grantedAt;

  /** Who attributed the role. Nullable: a role may be granted by the system (e.g. org creator). */
  @ManyToOne(fetch = FetchType.LAZY)
  private User grantedBy;
}
