package com.matheus.informacoes.importacoes.mapper;

import com.matheus.informacoes.importacoes.database.model.ItemProcessoEntity;
import com.matheus.informacoes.importacoes.dto.request.ItemProcessoDto;
import com.matheus.informacoes.importacoes.dto.response.ItemProcessoResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ItemProcessoMapper {

    @Mappings({
            @Mapping(target = "processo", ignore = true),
            @Mapping(target = "produtos", ignore = true),
            @Mapping(target = "especificacoesConfiguracao", ignore = true)
    })
    ItemProcessoEntity toEntity(ItemProcessoDto dto);

    @Mappings({
            @Mapping(source = "processo.idProcesso", target = "idProcesso"),
            @Mapping(source = "processo.codigoProcesso", target = "codigoProcesso"),
            @Mapping(source = "produtos.codigoAtual", target = "codigoAtual"),
            @Mapping(source = "produtos.idProduto", target = "idProduto"),
            @Mapping(source = "produtos.nome", target = "nomeProduto"),
    })
    ItemProcessoResponseDto toResponse(ItemProcessoEntity entity);

    @Mappings({
            @Mapping(source = "processo.idProcesso", target = "idProcesso"),
            @Mapping(source = "processo.codigoProcesso", target = "codigoProcesso"),
            @Mapping(source = "produtos.codigoAtual", target = "codigoAtual"),
            @Mapping(source = "produtos.idProduto", target = "idProduto"),
            @Mapping(source = "produtos.nome", target = "nomeProduto"),
    })
    List<ItemProcessoResponseDto> toResponseList(List<ItemProcessoEntity> dto);
}
