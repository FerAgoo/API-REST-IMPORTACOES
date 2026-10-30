package com.matheus.informacoes.importacoes.service;

import com.matheus.informacoes.importacoes.database.model.EspecificacoesConfiguracaoEntity;
import com.matheus.informacoes.importacoes.database.model.ItemProcessoEntity;
import com.matheus.informacoes.importacoes.database.repository.IEspecificacoesConfiguracaoRepository;
import com.matheus.informacoes.importacoes.database.repository.IItemProcessoRepository;
import com.matheus.informacoes.importacoes.dto.request.EspecificacaoConfiguracaoDto;
import com.matheus.informacoes.importacoes.dto.response.EspecificacoesConfiguracaoResponseDto;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.mapper.EspecificacoesConfiguracaoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class EspecificacaoConfiguracaoService {
    private final IEspecificacoesConfiguracaoRepository especificacoesConfiguracaoRepository;
    private final IItemProcessoRepository itemProcessoRepository;
    private final EspecificacoesConfiguracaoMapper mapper;

    public EspecificacoesConfiguracaoResponseDto criarEspecificacaoConfiguracao(EspecificacaoConfiguracaoDto especificacaoConfiguracaoDto) {
        ItemProcessoEntity itemProcesso = itemProcessoRepository.findById(especificacaoConfiguracaoDto.getItemProcessoId())
                .orElseThrow(() -> new NotFoundException("O Id do item/Processo informado não existe"));

        EspecificacoesConfiguracaoEntity entity = mapper.toEntity(especificacaoConfiguracaoDto);
        entity.setItemProcesso(itemProcesso);
        EspecificacoesConfiguracaoEntity savedEntity = especificacoesConfiguracaoRepository.save(entity);
        return mapper.toResponse(savedEntity);
    }
}
