package com.matheus.informacoes.importacoes.mapper;

import com.matheus.informacoes.importacoes.database.model.ProdutosEntity;
import com.matheus.informacoes.importacoes.dto.request.FabricanteRequestDto;
import com.matheus.informacoes.importacoes.dto.request.ProdutosDto;
import com.matheus.informacoes.importacoes.dto.response.ProdutosResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProdutosMapper {

    ProdutosEntity toEntity(ProdutosDto dto);

    @Mapping(source = "fabricante.nome", target = "nomeFabricante")
    ProdutosResponseDto toResponse(ProdutosEntity entity);

    @Mapping(source = "fabricante.nome", target = "nomeFabricante")
    List<ProdutosResponseDto> toResponseList(List<ProdutosEntity> entity);


}
