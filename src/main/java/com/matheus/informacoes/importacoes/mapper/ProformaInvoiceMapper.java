package com.matheus.informacoes.importacoes.mapper;

import com.matheus.informacoes.importacoes.database.model.ProformaInvoiceEntity;
import com.matheus.informacoes.importacoes.dto.request.ProformaInvoiceRequestDto;
import com.matheus.informacoes.importacoes.dto.response.ProformaInvoiceResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProformaInvoiceMapper {

    ProformaInvoiceEntity toEntity(ProformaInvoiceRequestDto dto);

    @Mappings({
            @Mapping(source = "processo.codigoProcesso", target = "codigoProcesso"),
            @Mapping(source = "processo.idProcesso", target = "idProcesso")
    })
    ProformaInvoiceResponseDto toResponse(ProformaInvoiceEntity entity);

    @Mappings({
            @Mapping(source = "processo.codigoProcesso", target = "codigoProcesso"),
            @Mapping(source = "processo.idProcesso", target = "idProcesso")
    })
    List<ProformaInvoiceResponseDto> toResponseList(List<ProformaInvoiceEntity> entities);

    @Mapping(target = "idProforma", ignore = true)
    @Mapping(target = "processo", ignore = true)
    void updateEntity(ProformaInvoiceRequestDto dto, @MappingTarget ProformaInvoiceEntity entity);
}
