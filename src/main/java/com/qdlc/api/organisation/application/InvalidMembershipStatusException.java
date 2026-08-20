package com.qdlc.api.organisation.application;
import com.qdlc.api.shared.error.ApiException;

import com.qdlc.api.organisation.domain.MembershipStatus;
import org.springframework.http.HttpStatus;

public class InvalidMembershipStatusException extends ApiException {
  public InvalidMembershipStatusException(Long id, MembershipStatus status) {
    super(
        HttpStatus.CONFLICT,
        "Membership " + id + " is " + status + " and cannot change status anymore");
  }
}
