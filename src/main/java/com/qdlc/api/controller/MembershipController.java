package com.qdlc.api.controller;

import com.qdlc.api.domain.dto.MembershipResponseDto;
import com.qdlc.api.domain.dto.RevokeMembershipRequestDto;
import com.qdlc.api.security.AuthUtils;
import com.qdlc.api.service.MembershipService;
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

  private final MembershipService membershipService;
  private final AuthUtils authUtils;

  /** The current user requests to join an organization. */
  @PostMapping("/organizations/{orgId}/memberships")
  @ResponseStatus(HttpStatus.CREATED)
  public MembershipResponseDto join(final @PathVariable Long orgId) {
    var currentUser = authUtils.getCurrentUser();
    log.info("POST /api/organizations/{}/memberships by user {}", orgId, currentUser.getId());
    return membershipService.join(currentUser, orgId);
  }

  /** Lists all memberships of an organization. */
  @GetMapping("/organizations/{orgId}/memberships")
  public List<MembershipResponseDto> list(final @PathVariable Long orgId) {
    log.info("GET /api/organizations/{}/memberships", orgId);
    return membershipService.listForOrganization(orgId);
  }

  /** Approves a pending membership. */
  @PostMapping("/memberships/{id}/approve")
  public MembershipResponseDto approve(final @PathVariable Long id) {
    var currentUser = authUtils.getCurrentUser();
    log.info("POST /api/memberships/{}/approve by user {}", id, currentUser.getId());
    return membershipService.approve(currentUser, id);
  }

  /** Revokes a membership with an optional reason. */
  @PostMapping("/memberships/{id}/revoke")
  public MembershipResponseDto revoke(
      final @PathVariable Long id, final @RequestBody @Valid RevokeMembershipRequestDto dto) {
    var currentUser = authUtils.getCurrentUser();
    log.info("POST /api/memberships/{}/revoke by user {}", id, currentUser.getId());
    return membershipService.revoke(currentUser, id, dto.reason());
  }

  /** The current user cancels their own membership. */
  @PostMapping("/memberships/{id}/cancel")
  public MembershipResponseDto cancel(final @PathVariable Long id) {
    var currentUser = authUtils.getCurrentUser();
    log.info("POST /api/memberships/{}/cancel by user {}", id, currentUser.getId());
    return membershipService.cancel(currentUser, id);
  }
}
