package com.qdlc.api.organisation.presentation;

import com.qdlc.api.organisation.application.OrganizationService;
import com.qdlc.api.organisation.application.dto.OrganizationResponseDto;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Slf4j
@AllArgsConstructor
@RestController
@PreAuthorize("hasRole('ADMIN')")
@RequestMapping("/admin/organizations")
public class OrganizationAdminController {
  private final OrganizationService organizationService;

  @PostMapping("/approve/{id}")
  @ResponseStatus(HttpStatus.ACCEPTED)
  public OrganizationResponseDto approveOrganization(final @PathVariable Long id) {
    log.info("POST /admin/organizations/approve called with {}", id);
    return organizationService.approve(id);
  }

  @PostMapping("/reject/{id}")
  @ResponseStatus(HttpStatus.ACCEPTED)
  public OrganizationResponseDto rejectOrganization(final @PathVariable Long id) {
    log.info("POST /admin/organizations/rect called with {}", id);
    return organizationService.reject(id);
  }
}
