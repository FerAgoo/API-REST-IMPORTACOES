package com.matheus.informacoes.importacoes.mapper;

import com.matheus.informacoes.importacoes.database.model.ProcessoEntity;
import com.matheus.informacoes.importacoes.dto.request.ProcessoRequestDto;
import com.matheus.informacoes.importacoes.dto.response.ProcessoResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProcessoMapper {

    @Mapping(target = "fabricante", ignore = true)
    ProcessoEntity toEntity(ProcessoRequestDto dto);

    @Mapping(source = "fabricante.nome", target = "nomeFabricante")
    ProcessoResponseDto toResponse(ProcessoEntity entity);

    @Mapping(source = "fabricante.nome", target = "nomeFabricante")
    List<ProcessoResponseDto> toResponseList(List<ProcessoEntity> entity);

    @Mapping(target = "fabricante", ignore = true)
    void updateEntity(ProcessoRequestDto dto, @MappingTarget ProcessoEntity entity);

}
