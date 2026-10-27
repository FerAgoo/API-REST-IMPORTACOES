package com.matheus.informacoes.importacoes.mapper;

import com.matheus.informacoes.importacoes.database.model.ProdutosEntity;
import com.matheus.informacoes.importacoes.dto.request.FabricanteRequestDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProdutosMapper {

    ProdutosEntity toEntity(FabricanteRequestDto dto);


}
