package com.qdlc.api.organisation.application.exception;

import com.qdlc.api.organisation.domain.enums.MembershipStatus;
import com.qdlc.api.shared.error.ApiException;
import org.springframework.http.HttpStatus;

public class InvalidMembershipStatusException extends ApiException {
  public InvalidMembershipStatusException(Long id, MembershipStatus status) {
    super(
        HttpStatus.CONFLICT,
        "Membership " + id + " is " + status + " and cannot change status anymore");
  }
}
