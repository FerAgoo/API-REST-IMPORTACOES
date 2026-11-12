package com.matheus.informacoes.importacoes.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.matheus.informacoes.importacoes.database.model.EspecificacaoTecnicaEntity;
import com.matheus.informacoes.importacoes.database.model.ProdutosEntity;
import com.matheus.informacoes.importacoes.database.repository.IEspecificacaoTecnicaRepository;
import com.matheus.informacoes.importacoes.database.repository.IProdutoRepository;
import com.matheus.informacoes.importacoes.dto.request.EspecificacaoTecnicaRequestDto;
import com.matheus.informacoes.importacoes.dto.response.EspecificacaoTecnicaResponseDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.ConflictException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.mapper.EspecificacaoTecnicaMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;


@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EspecificacaoTecnicaService {

    private final IEspecificacaoTecnicaRepository especificacaoTecnicaRepository;
    private final IProdutoRepository produtoRepository;
    private final EspecificacaoTecnicaMapper mapper;

    @Transactional
    public EspecificacaoTecnicaResponseDto criarOuAtualizar(Integer idProduto, EspecificacaoTecnicaRequestDto dto) {

        ProdutosEntity produto = produtoRepository.findById(idProduto)
                .orElseThrow(() -> new NotFoundException("O Id do produto informado não existe"));

        EspecificacaoTecnicaEntity entity = especificacaoTecnicaRepository.findByProdutos_IdProduto(idProduto)
                .orElseGet(() -> {
                    EspecificacaoTecnicaEntity nova = new EspecificacaoTecnicaEntity();
                    nova.setProdutos(produto);
                    return nova;
                });

        mapper.updateEntity(dto, entity);

        EspecificacaoTecnicaEntity savedEntity = especificacaoTecnicaRepository.save(entity);
        return mapper.toResponse(savedEntity);
    }

    public Page<EspecificacaoTecnicaResponseDto> getEspecificacaoTecnica(Pageable pageable) {
        return especificacaoTecnicaRepository.findAll(pageable).map(mapper::toResponse);
    }

    public EspecificacaoTecnicaResponseDto getEspecificacaoTecnicaById(Integer id){
        EspecificacaoTecnicaEntity especificacaoTecnica = especificacaoTecnicaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Especificacao tecnica nao encontrada"));
        return mapper.toResponse(especificacaoTecnica);
    }

    @Transactional
    public void deletar(Integer id) {
        EspecificacaoTecnicaEntity especificacaoTecnica = especificacaoTecnicaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Especificacao tecnica nao encontrada"));

        especificacaoTecnicaRepository.delete(especificacaoTecnica);
    }
}
