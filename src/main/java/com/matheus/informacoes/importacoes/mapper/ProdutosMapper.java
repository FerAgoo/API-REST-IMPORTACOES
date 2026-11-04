package com.matheus.informacoes.importacoes.mapper;

import com.matheus.informacoes.importacoes.database.model.ProdutosEntity;
import com.matheus.informacoes.importacoes.dto.request.ProdutosRequestDto;
import com.matheus.informacoes.importacoes.dto.response.ProdutosResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;


import java.util.List;

@Mapper(componentModel = "spring")
public interface ProdutosMapper {

    @Mapping(target = "fabricante", ignore = true)
    ProdutosEntity toEntity(ProdutosRequestDto dto);

    @Mapping(source = "fabricante.nome", target = "nomeFabricante")
    ProdutosResponseDto toResponse(ProdutosEntity entity);

    @Mapping(source = "fabricante.nome", target = "nomeFabricante")
    List<ProdutosResponseDto> toResponseList(List<ProdutosEntity> entity);

    void updateEntity(ProdutosRequestDto dto, @MappingTarget ProdutosEntity entity);


}
