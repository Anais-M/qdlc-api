package com.qdlc.api.tabletop.application;

import com.qdlc.api.shared.config.CentralMapperConfig;
import com.qdlc.api.tabletop.application.dto.GameResponseDto;
import com.qdlc.api.tabletop.domain.entity.Game;
import org.mapstruct.Mapper;

@Mapper(config = CentralMapperConfig.class)
public interface GameMapper {

  GameResponseDto toDto(Game game);
}
