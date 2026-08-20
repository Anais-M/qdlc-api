package com.qdlc.api.shared.config;

import org.mapstruct.MapperConfig;
import org.mapstruct.ReportingPolicy;

/**
 * Shared MapStruct configuration. Applying {@link ReportingPolicy#ERROR} makes the build fail when
 * a target property is left unmapped, forcing an explicit decision (map it or {@code ignore =
 * true}) whenever an entity gains a new field.
 */
@MapperConfig(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface CentralMapperConfig {}
