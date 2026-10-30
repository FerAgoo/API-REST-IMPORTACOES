package com.matheus.informacoes.importacoes.service;

import com.matheus.informacoes.importacoes.database.model.FabricanteEntity;
import com.matheus.informacoes.importacoes.database.model.ProcessoEntity;
import com.matheus.informacoes.importacoes.database.repository.*;
import com.matheus.informacoes.importacoes.dto.projection.ItemProcessoProjection;
import com.matheus.informacoes.importacoes.dto.projection.NotaFiscalProjection;
import com.matheus.informacoes.importacoes.dto.projection.ProformaInvoiceProjection;
import com.matheus.informacoes.importacoes.dto.request.ProcessoRequestDto;
import com.matheus.informacoes.importacoes.dto.response.ProcessoResponseDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.ConflictException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.mapper.ProcessoMapper;
import lombok.RequiredArgsConstructor;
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

    public List<ProcessoResponseDto> getAllProcessos() {
        List<ProcessoEntity> processoEntities = processoRepository.findAll();
        return mapper.toResponseList(processoEntities);
    }

    public List<ItemProcessoProjection> getItensProcesso(Integer idProcesso) throws NotFoundException {
        ProcessoEntity processo = processoRepository.findById(idProcesso)
                .orElseThrow(() -> new NotFoundException("Processo não existente"));

        List<ItemProcessoProjection> itemProcesso = itemProcessoRepository.findByProcesso(processo.getIdProcesso());

                return itemProcesso;
    }

    public List<ProformaInvoiceProjection>getProformas(Integer idProcesso) throws NotFoundException {
        ProcessoEntity processo = processoRepository.findById(idProcesso)
                .orElseThrow(() -> new NotFoundException("Processo não existente"));

        List<ProformaInvoiceProjection> proformaInvoice = proformaInvoiceRepository.findByIdProcesso(processo.getIdProcesso());

        return proformaInvoice;
    }

    public List<NotaFiscalProjection>getNotas(Integer idProcesso) throws NotFoundException {
        ProcessoEntity processo = processoRepository.findById(idProcesso)
                .orElseThrow(() -> new NotFoundException("Processo não existente"));

        List<NotaFiscalProjection> notaFiscal = notaFiscalRepository.findByIdProcesso(processo.getIdProcesso());
        return notaFiscal;
    }

}
