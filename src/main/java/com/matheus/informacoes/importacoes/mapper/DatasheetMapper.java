package com.matheus.informacoes.importacoes.mapper;

import com.matheus.informacoes.importacoes.database.model.DatasheetEntity;
import com.matheus.informacoes.importacoes.dto.request.DatasheetRequestDto;
import com.matheus.informacoes.importacoes.dto.response.DatasheetResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DatasheetMapper {

    @Mapping(target = "produtos", ignore = true)
    DatasheetEntity toEntity(DatasheetRequestDto dto);

    @Mappings({
            @Mapping(source = "produtos.idProduto", target = "idProduto"),
            @Mapping(source = "produtos.codigoAtual", target = "codigoAtual")
    })
    DatasheetResponseDto toResponse(DatasheetEntity entity);

    @Mappings({
            @Mapping(source = "produtos.idProduto", target = "idProduto"),
            @Mapping(source = "produtos.codigoAtual", target = "codigoAtual")
    })
    List<DatasheetResponseDto> toResponseList(List<DatasheetEntity> entities);

    @Mapping(target = "produtos", ignore = true)
    @Mapping(target = "idDatasheet", ignore = true)
    void updateEntity(DatasheetRequestDto dto, @MappingTarget DatasheetEntity entity);
}
