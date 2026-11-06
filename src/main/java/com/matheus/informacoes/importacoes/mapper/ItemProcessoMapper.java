package com.matheus.informacoes.importacoes.mapper;

import com.matheus.informacoes.importacoes.database.model.ItemProcessoEntity;
import com.matheus.informacoes.importacoes.dto.request.ItemProcessoRequestDto;
import com.matheus.informacoes.importacoes.dto.response.ItemProcessoResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ItemProcessoMapper {

    @Mappings({
            @Mapping(target = "processo", ignore = true),
            @Mapping(target = "produtos", ignore = true),
            @Mapping(target = "especificacoesConfiguracao", ignore = true)
    })
    ItemProcessoEntity toEntity(ItemProcessoRequestDto dto);

    @Mapping(target = "iditem", ignore = true)
    @Mapping(target = "processo", ignore = true)
    @Mapping(target = "produtos", ignore = true)
    @Mapping(target = "especificacoesConfiguracao", ignore = true)
    void updateEntity(ItemProcessoRequestDto dto, @MappingTarget ItemProcessoEntity entity);

    @Mappings({
            @Mapping(source = "processo.idProcesso", target = "idProcesso"),
            @Mapping(source = "processo.codigoProcesso", target = "codigoProcesso"),
            @Mapping(source = "produtos.codigoAtual", target = "codigoAtual"),
            @Mapping(source = "produtos.idProduto", target = "idProduto"),
            @Mapping(source = "produtos.nome", target = "nomeProduto"),
            @Mapping(source = "iditem", target = "idItem")
    })
    ItemProcessoResponseDto toResponse(ItemProcessoEntity entity);

    @Mappings({
            @Mapping(source = "processo.idProcesso", target = "idProcesso"),
            @Mapping(source = "processo.codigoProcesso", target = "codigoProcesso"),
            @Mapping(source = "produtos.codigoAtual", target = "codigoAtual"),
            @Mapping(source = "produtos.idProduto", target = "idProduto"),
            @Mapping(source = "produtos.nome", target = "nomeProduto"),
            @Mapping(source = "iditem", target = "idItem")
    })
    List<ItemProcessoResponseDto> toResponseList(List<ItemProcessoEntity> dto);
}
