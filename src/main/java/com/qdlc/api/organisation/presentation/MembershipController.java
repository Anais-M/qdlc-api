package com.qdlc.api.organisation.presentation;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.organisation.application.dto.MembershipResponseDto;
import com.qdlc.api.organisation.application.dto.RevokeMembershipRequestDto;
import com.qdlc.api.organisation.application.port.in.ApproveMembershipUseCase;
import com.qdlc.api.organisation.application.port.in.CancelMembershipUseCase;
import com.qdlc.api.organisation.application.port.in.JoinOrganizationUseCase;
import com.qdlc.api.organisation.application.port.in.ListMembershipsQuery;
import com.qdlc.api.organisation.application.port.in.RejectMembershipUseCase;
import com.qdlc.api.organisation.application.port.in.RevokeMembershipUseCase;
import com.qdlc.api.shared.security.CurrentUser;
import jakarta.validation.Valid;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** REST controller for organization memberships. */
@Slf4j
@AllArgsConstructor
@RestController
public class MembershipController {

  private final JoinOrganizationUseCase joinOrganization;
  private final ListMembershipsQuery listMemberships;
  private final ApproveMembershipUseCase approveMembership;
  private final RejectMembershipUseCase rejectMembership;
  private final RevokeMembershipUseCase revokeMembership;
  private final CancelMembershipUseCase cancelMembership;

  /** The current user requests to join an organization. */
  @PostMapping("/organizations/{orgId}/memberships")
  @ResponseStatus(HttpStatus.CREATED)
  public MembershipResponseDto join(@CurrentUser User currentUser, final @PathVariable Long orgId) {
    log.info("POST /api/organizations/{}/memberships by user {}", orgId, currentUser.getId());
    return joinOrganization.join(currentUser, orgId);
  }

  /** Lists all memberships of an organization. */
  @GetMapping("/organizations/{orgId}/memberships")
  public List<MembershipResponseDto> list(
      @CurrentUser User currentUser, final @PathVariable Long orgId) {
    log.info("GET /api/organizations/{}/memberships by user {}", orgId, currentUser.getId());
    return listMemberships.listForOrganization(currentUser, orgId);
  }

  /** Approves a pending membership. */
  @PostMapping("/memberships/{id}/approve")
  public MembershipResponseDto approve(@CurrentUser User currentUser, final @PathVariable Long id) {
    log.info("POST /api/memberships/{}/approve by user {}", id, currentUser.getId());
    return approveMembership.approve(currentUser, id);
  }

  /** Rejects a pending membership request. */
  @PostMapping("/memberships/{id}/reject")
  public MembershipResponseDto reject(@CurrentUser User currentUser, final @PathVariable Long id) {
    log.info("POST /api/memberships/{}/reject by user {}", id, currentUser.getId());
    return rejectMembership.reject(currentUser, id);
  }

  /** Revokes an active membership with a reason. */
  @PostMapping("/memberships/{id}/revoke")
  public MembershipResponseDto revoke(
      @CurrentUser User currentUser,
      final @PathVariable Long id,
      final @RequestBody @Valid RevokeMembershipRequestDto dto) {
    log.info("POST /api/memberships/{}/revoke by user {}", id, currentUser.getId());
    return revokeMembership.revoke(currentUser, id, dto.reason());
  }

  /** The current user cancels their own membership. */
  @PostMapping("/memberships/{id}/cancel")
  public MembershipResponseDto cancel(@CurrentUser User currentUser, final @PathVariable Long id) {
    log.info("POST /api/memberships/{}/cancel by user {}", id, currentUser.getId());
    return cancelMembership.cancel(currentUser, id);
  }
}
