package com.matheus.informacoes.importacoes.mapper;

import com.matheus.informacoes.importacoes.database.model.NotaFiscalEntity;
import com.matheus.informacoes.importacoes.dto.request.NotaFiscalRequestDto;
import com.matheus.informacoes.importacoes.dto.response.NotaFiscalResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring")
public interface NotaFiscalMapper {

    @Mapping(target = "processo", ignore = true)
    NotaFiscalEntity toEntity(NotaFiscalRequestDto dto);

    @Mappings({
            @Mapping(source = "processo.codigoProcesso", target = "codigoProcesso"),
            @Mapping(source = "processo.idProcesso", target = "idProcesso"),
            @Mapping(source = "codigo", target = "Codigo")
    })
    NotaFiscalResponseDto toResponse(NotaFiscalEntity entity);

    @Mappings({
            @Mapping(source = "processo.codigoProcesso", target = "codigoProcesso"),
            @Mapping(source = "processo.idProcesso", target = "idProcesso"),
            @Mapping(source = "codigo", target = "Codigo")
    })
    List<NotaFiscalResponseDto> toResponseList(List<NotaFiscalEntity> entity);

    @Mapping(target = "idNF", ignore = true)
    @Mapping(target = "processo", ignore = true)
    void updateEntity(NotaFiscalRequestDto dto, @MappingTarget NotaFiscalEntity entity);
}
