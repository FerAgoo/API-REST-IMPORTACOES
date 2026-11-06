package com.matheus.informacoes.importacoes.mapper;

import com.matheus.informacoes.importacoes.database.model.EspecificacoesConfiguracaoEntity;
import com.matheus.informacoes.importacoes.dto.request.EspecificacaoConfiguracaoRequestDto;
import com.matheus.informacoes.importacoes.dto.response.EspecificacoesConfiguracaoResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EspecificacoesConfiguracaoMapper {

    @Mapping(target = "itemProcesso",ignore = true)
    EspecificacoesConfiguracaoEntity toEntity(EspecificacaoConfiguracaoRequestDto dto);

    @Mapping(source = "itemProcesso.iditem", target = "idItemProcesso")
    EspecificacoesConfiguracaoResponseDto toResponse(EspecificacoesConfiguracaoEntity entity);

    @Mapping(source = "itemProcesso.iditem", target = "idItemProcesso")
    List<EspecificacoesConfiguracaoResponseDto> toResponseList(List<EspecificacoesConfiguracaoEntity> dto);

    @Mapping(target = "idEspecificacoesConfiguracao", ignore = true)
    @Mapping(target = "itemProcesso", ignore = true)
    void updateEntity(EspecificacaoConfiguracaoRequestDto dto, @MappingTarget EspecificacoesConfiguracaoEntity entity);
}
