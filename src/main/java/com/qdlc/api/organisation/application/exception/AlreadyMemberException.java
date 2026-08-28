package com.qdlc.api.organisation.application.exception;

import com.qdlc.api.shared.error.ApiException;
import org.springframework.http.HttpStatus;

public class AlreadyMemberException extends ApiException {
  public AlreadyMemberException(Integer userId, Long organizationId) {
    super(
        HttpStatus.CONFLICT,
        "User " + userId + " already has a membership in organization " + organizationId);
  }
}
