package com.matheus.informacoes.importacoes.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.matheus.informacoes.importacoes.database.model.DatasheetEntity;
import com.matheus.informacoes.importacoes.database.model.ProdutosEntity;
import com.matheus.informacoes.importacoes.database.repository.IDatasheetRepository;
import com.matheus.informacoes.importacoes.database.repository.IProdutoRepository;
import com.matheus.informacoes.importacoes.dto.request.DatasheetRequestDto;
import com.matheus.informacoes.importacoes.dto.response.DatasheetResponseDto;
import com.matheus.informacoes.importacoes.exception.ConflictException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.mapper.DatasheetMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DatasheetService {

    private final IDatasheetRepository datasheetRepository;
    private final IProdutoRepository produtoRepository;
    private final DatasheetMapper mapper;

    @Transactional
    public DatasheetResponseDto criarOuAtualizar(Integer id, DatasheetRequestDto dto) {

        ProdutosEntity produto = produtoRepository.findByIdProduto(id)
                .orElseThrow(() -> new NotFoundException("O id de produto informado não existe"));

        DatasheetEntity entity = datasheetRepository.findByProdutos_IdProduto(id)
                .orElseGet(() -> {
                    DatasheetEntity nova = new DatasheetEntity();
                    nova.setProdutos(produto);
                    return nova;
                });

        mapper.updateEntity(dto, entity);

        DatasheetEntity savedEntity = datasheetRepository.save(entity);
        return mapper.toResponse(savedEntity);
    }

    public Page<DatasheetResponseDto> getDatasheet(Pageable pageable) {
        return datasheetRepository.findAll(pageable).map(mapper::toResponse);
    }

    public DatasheetResponseDto getDatasheetById(Integer id){
        DatasheetEntity datasheetEntity = datasheetRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("O datasheet com id informado não existe"));
        return mapper.toResponse(datasheetEntity);
    }

    @Transactional
    public void deletar(Integer id) {
        DatasheetEntity datasheet = datasheetRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("O datasheet com id informado não existe"));

        datasheetRepository.delete(datasheet);
    }
}
