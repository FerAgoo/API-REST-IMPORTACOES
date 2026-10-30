package com.matheus.informacoes.importacoes.service;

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

@Service
@RequiredArgsConstructor
public class EspecificacaoTecnicaService {

    private final IEspecificacaoTecnicaRepository especificacaoTecnicaRepository;
    private final IProdutoRepository produtoRepository;
    private final EspecificacaoTecnicaMapper mapper;

    public EspecificacaoTecnicaResponseDto criarEspecificacaoTecnica(EspecificacaoTecnicaRequestDto especificacaoTecnicaRequestDto) {

        ProdutosEntity produto = produtoRepository.findById(especificacaoTecnicaRequestDto.getIdProduto())
                .orElseThrow(() -> new NotFoundException("O Id do produto informado não existe"));

        EspecificacaoTecnicaEntity especificacaoTecnica = especificacaoTecnicaRepository.findById(especificacaoTecnicaRequestDto.getIdProduto())
                        .orElse(null);

        if (especificacaoTecnica != null) {
            throw new ConflictException(" O Produto já possui uma especificação técnica");
        }

        EspecificacaoTecnicaEntity entity = mapper.toEntity(especificacaoTecnicaRequestDto);
        entity.setProdutos(produto);
        EspecificacaoTecnicaEntity savedEntity =  especificacaoTecnicaRepository.save(entity);
        return mapper.toResponse(savedEntity);
    }
}
