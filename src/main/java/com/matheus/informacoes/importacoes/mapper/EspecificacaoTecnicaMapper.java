package com.matheus.informacoes.importacoes.mapper;

import com.matheus.informacoes.importacoes.database.model.EspecificacaoTecnicaEntity;
import com.matheus.informacoes.importacoes.dto.request.EspecificacaoTecnicaRequestDto;
import com.matheus.informacoes.importacoes.dto.response.EspecificacaoTecnicaResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EspecificacaoTecnicaMapper {

    @Mapping(target = "produtos", ignore = true)
    EspecificacaoTecnicaEntity toEntity(EspecificacaoTecnicaRequestDto dto);

    @Mappings({
            @Mapping(source = "produtos.nome", target = "nomeProduto"),
            @Mapping(source = "produtos.codigoAtual", target = "codigoAtual"),
            @Mapping(source = "produtos.idProduto", target = "idProduto")
    })
    EspecificacaoTecnicaResponseDto toResponse(EspecificacaoTecnicaEntity entity);

    @Mappings({
            @Mapping(source = "produtos.nome", target = "nomeProduto"),
            @Mapping(source = "produtos.codigoAtual", target = "codigoAtual"),
            @Mapping(source = "produtos.idProduto", target = "idProduto")
    })
    List<EspecificacaoTecnicaResponseDto> toResponseList(List<EspecificacaoTecnicaEntity> entity);
}
