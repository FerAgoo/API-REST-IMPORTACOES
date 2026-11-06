package com.matheus.informacoes.importacoes.service;

import com.matheus.informacoes.importacoes.database.model.EspecificacoesConfiguracaoEntity;
import com.matheus.informacoes.importacoes.database.model.ItemProcessoEntity;
import com.matheus.informacoes.importacoes.database.repository.IEspecificacoesConfiguracaoRepository;
import com.matheus.informacoes.importacoes.database.repository.IItemProcessoRepository;
import com.matheus.informacoes.importacoes.database.specification.EspecificacaoConfiguracaoSpecification;
import com.matheus.informacoes.importacoes.dto.request.EspecificacaoConfiguracaoRequestDto;
import com.matheus.informacoes.importacoes.dto.response.EspecificacoesConfiguracaoResponseDto;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.mapper.EspecificacoesConfiguracaoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EspecificacaoConfiguracaoService {
    private final IEspecificacoesConfiguracaoRepository especificacoesConfiguracaoRepository;
    private final IItemProcessoRepository itemProcessoRepository;
    private final EspecificacoesConfiguracaoMapper mapper;

    @Transactional
    public EspecificacoesConfiguracaoResponseDto criarEspecificacaoConfiguracao(EspecificacaoConfiguracaoRequestDto especificacaoConfiguracaoRequestDto) {
        ItemProcessoEntity itemProcesso = itemProcessoRepository.findById(especificacaoConfiguracaoRequestDto.getItemProcessoId())
                .orElseThrow(() -> new NotFoundException("O Id do item/Processo informado não existe"));

        EspecificacoesConfiguracaoEntity entity = mapper.toEntity(especificacaoConfiguracaoRequestDto);
        entity.setItemProcesso(itemProcesso);
        EspecificacoesConfiguracaoEntity savedEntity = especificacoesConfiguracaoRepository.save(entity);
        return mapper.toResponse(savedEntity);
    }

    public List<EspecificacoesConfiguracaoResponseDto> listar(Integer idItem, String serie, String lote) {
        Specification<EspecificacoesConfiguracaoEntity> spec = EspecificacaoConfiguracaoSpecification.comFiltros(idItem, serie, lote);

        List<EspecificacoesConfiguracaoEntity> rastreios = especificacoesConfiguracaoRepository.findAll(spec);

        return mapper.toResponseList(rastreios);
    }

    public List<EspecificacoesConfiguracaoResponseDto> listarPorItem(Integer idItem) {
        if (!itemProcessoRepository.existsById(idItem)) {
            throw new NotFoundException("Item do processo não encontrado");
        }

        List<EspecificacoesConfiguracaoEntity> rastreios = especificacoesConfiguracaoRepository.findByItemProcesso_Iditem(idItem);
        return mapper.toResponseList(rastreios);
    }
}
