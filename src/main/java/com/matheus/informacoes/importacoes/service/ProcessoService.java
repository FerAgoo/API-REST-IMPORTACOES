package com.matheus.informacoes.importacoes.service;

import com.matheus.informacoes.importacoes.database.model.FabricanteEntity;
import com.matheus.informacoes.importacoes.database.model.ProcessoEntity;
import com.matheus.informacoes.importacoes.database.repository.*;
import com.matheus.informacoes.importacoes.dto.projection.ItemProcessoProjection;
import com.matheus.informacoes.importacoes.dto.projection.NotaFiscalProjection;
import com.matheus.informacoes.importacoes.dto.projection.ProcessoProjection;
import com.matheus.informacoes.importacoes.dto.projection.ProformaInvoiceProjection;
import com.matheus.informacoes.importacoes.dto.request.ProcessoDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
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

    public void criarProcesso(ProcessoDto processoDto) throws BadRequestException, NotFoundException {
        FabricanteEntity fabricante = fabricanteRepository.findById(processoDto.getFabricante())
                .orElseThrow(() -> new NotFoundException("Fabricante nao encontrado"));


        ProcessoEntity processo = processoRepository.findByCodigoProcesso(processoDto.getCodigoProcesso())
                .orElse(null);

        if(processo != null){
            throw new BadRequestException("Codigo do processo ja existe");
        }

        processoRepository.save(ProcessoEntity.builder()
                        .codigoProcesso(processoDto.getCodigoProcesso())
                        .modal(processoDto.getModal())
                        .trade(processoDto.getTrade())
                        .fabricante(fabricante)
                        .build());
    }
    public ProcessoDto getProcessoByCodigo(String codigoProcesso) throws NotFoundException {
         ProcessoEntity processo = processoRepository.findByCodigoProcesso(codigoProcesso)
                .orElseThrow(() -> new NotFoundException("Processo não encontrado"));

         return ProcessoDto.builder()
                 .codigoProcesso(processo.getCodigoProcesso())
                 .modal(processo.getModal())
                 .trade(processo.getTrade())
                 .fabricante(processo.getFabricante().getIdFabricante())
                 .build();
    }

    public List<ProcessoProjection> getAllProcessos() {
        return processoRepository.findAllProcessos();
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
