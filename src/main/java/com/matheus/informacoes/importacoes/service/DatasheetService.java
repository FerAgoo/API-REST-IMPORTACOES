package com.matheus.informacoes.importacoes.service;

import com.matheus.informacoes.importacoes.database.model.DatasheetEntity;
import com.matheus.informacoes.importacoes.database.model.ProdutosEntity;
import com.matheus.informacoes.importacoes.database.repository.IDatasheetRepository;
import com.matheus.informacoes.importacoes.database.repository.IProdutoRepository;
import com.matheus.informacoes.importacoes.dto.request.DatasheetDto;
import com.matheus.informacoes.importacoes.dto.response.DatasheetResponseDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.ConflictException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.mapper.DatasheetMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class DatasheetService {

    private final IDatasheetRepository datasheetRepository;
    private final IProdutoRepository produtoRepository;
    private final DatasheetMapper mapper;

    public DatasheetResponseDto criarDatasheet(DatasheetDto datasheetDto){
        ProdutosEntity produto = produtoRepository.findByIdProduto(datasheetDto.getIdProduto())
            .orElseThrow(() -> new NotFoundException("O id de produto informado não existe"));

        DatasheetEntity datasheet = datasheetRepository.findById(datasheetDto.getIdProduto())
                .orElse(null);

            if (datasheet != null) {
                throw new ConflictException("O produto já possui um datasheet cadastrado");
            }

        DatasheetEntity entity = mapper.toEntity(datasheetDto);
        entity.setProdutos(produto);
        DatasheetEntity savedEntity = datasheetRepository.save(entity);
        return mapper.toResponse(savedEntity);
    }
}
