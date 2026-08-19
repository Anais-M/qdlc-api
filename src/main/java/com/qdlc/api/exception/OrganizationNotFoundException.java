package com.qdlc.api.exception;

import org.springframework.http.HttpStatus;

public class OrganizationNotFoundException extends ApiException {
  public OrganizationNotFoundException(Long id) {
    super(HttpStatus.NOT_FOUND, "Organization not found with ID : " + id);
  }
}
