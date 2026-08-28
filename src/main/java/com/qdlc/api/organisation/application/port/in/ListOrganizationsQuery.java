package com.qdlc.api.organisation.application.port.in;

import com.qdlc.api.organisation.application.dto.OrganizationResponseDto;
import java.util.List;

public interface ListOrganizationsQuery {
  List<OrganizationResponseDto> getAll();
}
