package com.matheus.informacoes.importacoes.service;

import com.matheus.informacoes.importacoes.database.model.ItemProcessoEntity;
import com.matheus.informacoes.importacoes.database.model.ProcessoEntity;
import com.matheus.informacoes.importacoes.database.model.ProdutosEntity;
import com.matheus.informacoes.importacoes.database.repository.IItemProcessoRepository;
import com.matheus.informacoes.importacoes.database.repository.IProcessoRepository;
import com.matheus.informacoes.importacoes.database.repository.IProdutoRepository;
import com.matheus.informacoes.importacoes.database.specification.ItemProcessoSpecification;
import com.matheus.informacoes.importacoes.dto.request.ItemProcessoRequestDto;
import com.matheus.informacoes.importacoes.dto.response.ItemProcessoResponseDto;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.mapper.ItemProcessoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemProcessoService {

    private final IItemProcessoRepository itemProcessoRepository;
    private final IProcessoRepository  processoRepository;
    private final IProdutoRepository produtoRepository;
    private final ItemProcessoMapper mapper;

    public ItemProcessoResponseDto criarItemProcesso(ItemProcessoRequestDto itemProcessoRequestDto) {

        ProcessoEntity processo = processoRepository.findById(itemProcessoRequestDto.getIdProcesso())
                .orElseThrow(() -> new NotFoundException("Id do processo não encontrado"));

        ProdutosEntity produtos = produtoRepository.findById(itemProcessoRequestDto.getIdProduto())
                .orElseThrow(() -> new NotFoundException("O produto não existe"));

        ItemProcessoEntity entity = mapper.toEntity(itemProcessoRequestDto);
        entity.setProdutos(produtos);
        entity.setProcesso(processo);
        ItemProcessoEntity savedEntity = itemProcessoRepository.save(entity);
        return mapper.toResponse(savedEntity);
    }

    public List<ItemProcessoResponseDto> listar(Integer idProcesso, Integer idProduto) {
        Specification<ItemProcessoEntity> spec = ItemProcessoSpecification.comFiltros(idProcesso, idProduto);

        List<ItemProcessoEntity> itens = itemProcessoRepository.findAll(spec);

        return mapper.toResponseList(itens);
    }
}
