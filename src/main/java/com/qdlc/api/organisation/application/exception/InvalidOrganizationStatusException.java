package com.qdlc.api.organisation.application.exception;

import com.qdlc.api.organisation.domain.enums.OrganizationStatus;
import com.qdlc.api.shared.error.ApiException;
import org.springframework.http.HttpStatus;

public class InvalidOrganizationStatusException extends ApiException {
  public InvalidOrganizationStatusException(Long id, OrganizationStatus status) {
    super(
        HttpStatus.CONFLICT,
        "Organization " + id + " is " + status + " and cannot change status anymore");
  }
}
