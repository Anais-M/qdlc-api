package com.qdlc.api.organisation.domain.exception;

import com.qdlc.api.shared.error.ApiException;
import org.springframework.http.HttpStatus;

public class OrganizationNotFoundException extends ApiException {
  public OrganizationNotFoundException(Long id) {
    super(HttpStatus.NOT_FOUND, "Organization not found with ID : " + id);
  }
}
