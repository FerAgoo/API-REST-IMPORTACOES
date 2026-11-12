package com.matheus.informacoes.importacoes.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.matheus.informacoes.importacoes.database.model.ItemProcessoEntity;
import com.matheus.informacoes.importacoes.database.model.ProcessoEntity;
import com.matheus.informacoes.importacoes.database.model.ProdutosEntity;
import com.matheus.informacoes.importacoes.database.repository.IItemProcessoRepository;
import com.matheus.informacoes.importacoes.database.repository.IProcessoRepository;
import com.matheus.informacoes.importacoes.database.repository.IProdutoRepository;
import com.matheus.informacoes.importacoes.database.specification.ItemProcessoSpecification;
import com.matheus.informacoes.importacoes.dto.request.ItemProcessoRequestDto;
import com.matheus.informacoes.importacoes.dto.response.ItemProcessoResponseDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.mapper.ItemProcessoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ItemProcessoService {

    private final IItemProcessoRepository itemProcessoRepository;
    private final IProcessoRepository  processoRepository;
    private final IProdutoRepository produtoRepository;
    private final ItemProcessoMapper mapper;

    @Transactional
    public ItemProcessoResponseDto criarItemProcesso(Integer idProcesso, ItemProcessoRequestDto dto) {
        ProcessoEntity processo = processoRepository.findById(idProcesso)
                .orElseThrow(() -> new NotFoundException("Id do processo não encontrado"));

        ItemProcessoEntity item = mapper.toEntity(dto);
        item.setProcesso(processo);
        item.setProdutos(buscarProduto(dto.getIdProduto()));
        return mapper.toResponse(itemProcessoRepository.save(item));
    }

    @Transactional
    public ItemProcessoResponseDto atualizar(Integer id, ItemProcessoRequestDto dto) {
        ItemProcessoEntity item = itemProcessoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Item do processo não encontrado"));

        mapper.updateEntity(dto, item);
        item.setProdutos(buscarProduto(dto.getIdProduto()));
        return mapper.toResponse(itemProcessoRepository.save(item));
    }

    @Transactional
    public void deletar(Integer id) {
        ItemProcessoEntity item = itemProcessoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Item do processo não encontrado"));

        if (!item.getEspecificacoesConfiguracao().isEmpty()) {
            throw new BadRequestException("Não é possível excluir um item de processo com rastreios vinculados");
        }

        itemProcessoRepository.delete(item);
    }

    private ProdutosEntity buscarProduto(Integer idProduto) {
        return produtoRepository.findById(idProduto)
                .orElseThrow(() -> new NotFoundException("O produto não existe"));
    }

    public Page<ItemProcessoResponseDto> listar(Integer idProcesso, Integer idProduto, Pageable pageable) {
        Specification<ItemProcessoEntity> spec = ItemProcessoSpecification.comFiltros(idProcesso, idProduto);

        return itemProcessoRepository.findAll(spec, pageable).map(mapper::toResponse);
    }

    public ItemProcessoResponseDto buscarPorId(Integer id) {
        ItemProcessoEntity item = itemProcessoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Item do processo não encontrado"));

        return mapper.toResponse(item);
    }
}
