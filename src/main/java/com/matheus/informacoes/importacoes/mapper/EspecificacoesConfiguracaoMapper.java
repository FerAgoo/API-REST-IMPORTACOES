package com.matheus.informacoes.importacoes.mapper;

import com.matheus.informacoes.importacoes.database.model.EspecificacoesConfiguracaoEntity;
import com.matheus.informacoes.importacoes.dto.request.EspecificacaoConfiguracaoDto;
import com.matheus.informacoes.importacoes.dto.response.EspecificacoesConfiguracaoResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EspecificacoesConfiguracaoMapper {

    @Mapping(target = "itemProcesso",ignore = true)
    EspecificacoesConfiguracaoEntity toEntity(EspecificacaoConfiguracaoDto dto);

    @Mapping(source = "itemProcesso.iditem", target = "idItemProcesso")
    EspecificacoesConfiguracaoResponseDto toResponse(EspecificacoesConfiguracaoEntity entity);

    @Mapping(source = "itemProcesso.iditem", target = "idItemProcesso")
    List<EspecificacoesConfiguracaoResponseDto> toResponseList(List<EspecificacoesConfiguracaoEntity> dto);
}
