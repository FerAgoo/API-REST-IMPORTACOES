package com.matheus.informacoes.importacoes.mapper;

import com.matheus.informacoes.importacoes.database.model.FabricanteEntity;
import com.matheus.informacoes.importacoes.dto.request.FabricanteRequestDto;
import com.matheus.informacoes.importacoes.dto.response.FabricanteResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface FabricanteMapper {

    FabricanteEntity toEntity(FabricanteRequestDto dto);

    FabricanteResponseDto toResponse(FabricanteEntity entity);

    List<FabricanteResponseDto> toResponseList(List<FabricanteEntity> entity);

    void updateEntityFromDto(FabricanteRequestDto dto, @MappingTarget FabricanteEntity entity);
}
