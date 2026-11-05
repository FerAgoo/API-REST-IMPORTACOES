package com.matheus.informacoes.importacoes.service;

import com.matheus.informacoes.importacoes.database.model.*;
import com.matheus.informacoes.importacoes.database.repository.*;
import com.matheus.informacoes.importacoes.database.specification.ProcessoSpecification;
import com.matheus.informacoes.importacoes.database.specification.ProdutoSpecification;
import com.matheus.informacoes.importacoes.dto.request.ProcessoRequestDto;
import com.matheus.informacoes.importacoes.dto.response.*;
import com.matheus.informacoes.importacoes.exception.ConflictException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.mapper.ItemProcessoMapper;
import com.matheus.informacoes.importacoes.mapper.NotaFiscalMapper;
import com.matheus.informacoes.importacoes.mapper.ProcessoMapper;
import com.matheus.informacoes.importacoes.mapper.ProformaInvoiceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProcessoService {

    private final IProcessoRepository processoRepository;
    private final IFabricanteRepository fabricanteRepository;
    private final IItemProcessoRepository  itemProcessoRepository;
    private final IProformaInvoiceRepository   proformaInvoiceRepository;
    private final INotaFiscalRepository  notaFiscalRepository;
    private final ProcessoMapper mapper;
    private final ItemProcessoMapper itemProcessoMapper;
    private final NotaFiscalMapper notaFiscalMapper;
    private final ProformaInvoiceMapper  proformaInvoiceMapper;

    public ProcessoResponseDto criarProcesso(ProcessoRequestDto processoRequestDto) {
        FabricanteEntity fabricante = fabricanteRepository.findById(processoRequestDto.getFabricante())
                .orElseThrow(() -> new NotFoundException("Fabricante nao encontrado"));

        ProcessoEntity processo = processoRepository.findByCodigoProcesso(processoRequestDto.getCodigoProcesso())
                .orElse(null);

        if(processo != null){
            throw new ConflictException("Codigo do processo ja existe");
        }

        ProcessoEntity entity = mapper.toEntity(processoRequestDto);
        entity.setFabricante(fabricante);
        ProcessoEntity savedEntity = processoRepository.save(entity);
        return mapper.toResponse(savedEntity);
    }

    public ProcessoResponseDto getProcessoByCodigo(String codigoProcesso) {
         ProcessoEntity processo = processoRepository.findByCodigoProcesso(codigoProcesso)
                .orElseThrow(() -> new NotFoundException("Processo não encontrado"));

         return mapper.toResponse(processo);
    }

    public List<ItemProcessoResponseDto> getItensProcesso(Integer idProcesso) {
        ProcessoEntity processo = processoRepository.findById(idProcesso)
                .orElseThrow(() -> new NotFoundException("Processo não existente"));

        List<ItemProcessoEntity> itemProcesso = itemProcessoRepository.findByProcesso_IdProcesso(processo.getIdProcesso());
        return itemProcessoMapper.toResponseList(itemProcesso);
    }

    public List<ProformaInvoiceResponseDto>getProformas(Integer idProcesso) {
        ProcessoEntity processo = processoRepository.findById(idProcesso)
                .orElseThrow(() -> new NotFoundException("Processo não existente"));

        List<ProformaInvoiceEntity> proformaInvoice = proformaInvoiceRepository.findByProcesso_IdProcesso(processo.getIdProcesso());

        return proformaInvoiceMapper.toResponseList(proformaInvoice);
    }

    public List<NotaFiscalResponseDto>getNotas(Integer idProcesso) {
        ProcessoEntity processo = processoRepository.findById(idProcesso)
                .orElseThrow(() -> new NotFoundException("Processo não existente"));

        List<NotaFiscalEntity> notaFiscal = notaFiscalRepository.findByProcesso_IdProcesso(processo.getIdProcesso());
        return notaFiscalMapper.toResponseList(notaFiscal);
    }

    public List<ProcessoResponseDto> listar(Integer idFabricante, String modal, String trade) {
        Specification<ProcessoEntity> spec = ProcessoSpecification.comFiltros(idFabricante, modal, trade);

        List<ProcessoEntity> processos = processoRepository.findAll(spec);

        return mapper.toResponseList(processos);
    }

}
