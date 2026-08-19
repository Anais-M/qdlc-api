package com.qdlc.api.exception;

import com.qdlc.api.domain.entity.MembershipStatus;
import org.springframework.http.HttpStatus;

public class InvalidMembershipStatusException extends ApiException {
  public InvalidMembershipStatusException(Long id, MembershipStatus status) {
    super(
        HttpStatus.CONFLICT,
        "Membership " + id + " is " + status + " and cannot change status anymore");
  }
}
