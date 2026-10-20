package com.matheus.informacoes.importacoes.service;

import com.matheus.informacoes.importacoes.database.model.ItemProcessoEntity;
import com.matheus.informacoes.importacoes.database.repository.IEspecificacaoTecnicaRepository;
import com.matheus.informacoes.importacoes.database.repository.IEspecificacoesConfiguracaoRepository;
import com.matheus.informacoes.importacoes.database.repository.IItemProcessoRepository;
import com.matheus.informacoes.importacoes.dto.EspecificacaoConfiguracaoDto;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class EspecificacaoConfiguracaoService {
    private final IEspecificacoesConfiguracaoRepository especificacoesConfiguracaoRepository;
    private final IItemProcessoRepository itemProcessoRepository;

    public void criarEspecificacaoConfiguracao(EspecificacaoConfiguracaoDto especificacaoConfiguracaoDto) throws NotFoundException {
        ItemProcessoEntity itemProcesso = itemProcessoRepository.findById(especificacaoConfiguracaoDto.getItemProcessoId())
                .orElseThrow(() -> new NotFoundException("O Id do item/Processo informado não existe"));



    }
}
