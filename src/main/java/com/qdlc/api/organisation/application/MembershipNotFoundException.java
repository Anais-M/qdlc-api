package com.qdlc.api.organisation.application;

import com.qdlc.api.shared.error.ApiException;
import org.springframework.http.HttpStatus;

public class MembershipNotFoundException extends ApiException {
  public MembershipNotFoundException(Long id) {
    super(HttpStatus.NOT_FOUND, "Membership not found with ID : " + id);
  }
}
