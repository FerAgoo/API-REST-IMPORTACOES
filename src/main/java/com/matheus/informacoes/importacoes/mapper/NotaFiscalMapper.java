package com.matheus.informacoes.importacoes.mapper;

import com.matheus.informacoes.importacoes.database.model.NotaFiscalEntity;
import com.matheus.informacoes.importacoes.dto.request.NotaFiscalDto;
import com.matheus.informacoes.importacoes.dto.response.NotaFiscalResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface NotaFiscalMapper {

    @Mapping(target = "processo", ignore = true)
    NotaFiscalEntity toEntity(NotaFiscalDto dto);

    @Mappings({
            @Mapping(source = "processo.codigoProcesso", target = "codigoProcesso"),
            @Mapping(source = "processo.idProcesso", target = "idProcesso")
    })
    NotaFiscalResponseDto toResponse(NotaFiscalEntity entity);

    @Mappings({
            @Mapping(source = "processo.codigoProcesso", target = "codigoProcesso"),
            @Mapping(source = "processo.idProcesso", target = "idProcesso")
    })
    List<NotaFiscalResponseDto> toResponseList(List<NotaFiscalEntity> entity);
}
