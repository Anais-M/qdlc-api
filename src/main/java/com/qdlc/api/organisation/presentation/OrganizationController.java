package com.qdlc.api.organisation.presentation;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.organisation.application.dto.CreateOrganizationRequestDto;
import com.qdlc.api.organisation.application.dto.OrganizationResponseDto;
import com.qdlc.api.organisation.application.port.in.CreateOrganizationUseCase;
import com.qdlc.api.organisation.application.port.in.GetOrganizationQuery;
import com.qdlc.api.organisation.application.port.in.ListOrganizationsQuery;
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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** REST controller for organizations (the multi-tenant unit). */
@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/organizations")
public class OrganizationController {

  private final CreateOrganizationUseCase createOrganization;
  private final GetOrganizationQuery getOrganization;
  private final ListOrganizationsQuery listOrganizations;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public OrganizationResponseDto create(
      final @CurrentUser User user, final @RequestBody @Valid CreateOrganizationRequestDto dto) {
    log.info("POST /api/organizations called with {}", dto.name());
    return createOrganization.create(dto, user);
  }

  @GetMapping("/{id}")
  public OrganizationResponseDto get(final @PathVariable Long id) {
    log.info("GET /api/organizations/{} called", id);
    return getOrganization.get(id);
  }

  @GetMapping
  public List<OrganizationResponseDto> getAll() {
    log.info("GET /api/organizations called");
    return listOrganizations.getAll();
  }
}
