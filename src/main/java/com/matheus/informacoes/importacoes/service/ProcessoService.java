package com.matheus.informacoes.importacoes.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.matheus.informacoes.importacoes.database.model.*;
import com.matheus.informacoes.importacoes.database.repository.*;
import com.matheus.informacoes.importacoes.database.specification.ProcessoSpecification;
import com.matheus.informacoes.importacoes.dto.request.ProcessoFiltro;
import com.matheus.informacoes.importacoes.dto.request.ProcessoPatchRequestDto;
import com.matheus.informacoes.importacoes.dto.request.ProcessoRequestDto;
import com.matheus.informacoes.importacoes.dto.response.*;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.ConflictException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.mapper.ItemProcessoMapper;
import com.matheus.informacoes.importacoes.mapper.NotaFiscalMapper;
import com.matheus.informacoes.importacoes.mapper.ProcessoMapper;
import com.matheus.informacoes.importacoes.mapper.ProformaInvoiceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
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

    @Transactional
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
        validarDatas(entity);
        ProcessoEntity savedEntity = processoRepository.save(entity);
        return mapper.toResponse(savedEntity);
    }

    public ProcessoResponseDto getProcessoById(Integer id) {
        ProcessoEntity processo = processoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Processo não encontrado"));

        return mapper.toResponse(processo);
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

    public Page<ProcessoResponseDto> listar(ProcessoFiltro filtro, Pageable pageable) {
        if (filtro.possuiPeriodoInvertido()) {
            throw new BadRequestException("A data inicial do período não pode ser posterior à data final");
        }

        Specification<ProcessoEntity> spec = ProcessoSpecification.comFiltros(filtro);

        return processoRepository.findAll(spec, pageable).map(mapper::toResponse);
    }

    @Transactional
    public ProcessoResponseDto atualizar(ProcessoRequestDto processoRequestDto, Integer id) {
        ProcessoEntity processo = processoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Id do processo não encontrado"));

        FabricanteEntity fabricante = fabricanteRepository.findById(processoRequestDto.getFabricante())
                .orElseThrow(() -> new NotFoundException("Id do fabricante não encontrado"));

        validarCodigoUnico(processoRequestDto.getCodigoProcesso(), id);

        mapper.updateEntity(processoRequestDto, processo);
        processo.setFabricante(fabricante);
        validarDatas(processo);
        return mapper.toResponse(processoRepository.save(processo));
    }

    @Transactional
    public ProcessoResponseDto atualizarParcialmente(Integer id, ProcessoPatchRequestDto dto) {
        ProcessoEntity processo = processoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Id do processo não encontrado"));

        if (dto.getCodigoProcesso() != null) {
            validarCodigoUnico(dto.getCodigoProcesso(), id);
        }

        mapper.patchEntity(dto, processo);

        if (dto.getFabricante() != null) {
            processo.setFabricante(buscarFabricante(dto.getFabricante()));
        }

        validarDatas(processo);
        return mapper.toResponse(processoRepository.save(processo));
    }

    @Transactional
    public void deletar(Integer id) {
        ProcessoEntity processo = processoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Id do processo não encontrado"));

        if (possuiVinculos(processo)) {
            throw new BadRequestException("Não é possível excluir um processo com itens ou documentos vinculados");
        }

        processoRepository.delete(processo);
    }

    private boolean possuiVinculos(ProcessoEntity processo) {
        return !processo.getItemProcesso().isEmpty()
                || !processo.getProformaInvoice().isEmpty()
                || !processo.getNotaFiscal().isEmpty();
    }

    private FabricanteEntity buscarFabricante(Integer idFabricante) {
        return fabricanteRepository.findById(idFabricante)
                .orElseThrow(() -> new NotFoundException("Id do fabricante não encontrado"));
    }

    private void validarDatas(ProcessoEntity processo) {
        LocalDate embarque = processo.getDataEmbarque();

        if (embarque == null) {
            return;
        }

        if (processo.getDataChegada() != null && processo.getDataChegada().isBefore(embarque)) {
            throw new BadRequestException("A data de chegada não pode ser anterior à data de embarque");
        }

        if (processo.getPrevisaoChegada() != null && processo.getPrevisaoChegada().isBefore(embarque)) {
            throw new BadRequestException("A previsão de chegada não pode ser anterior à data de embarque");
        }
    }

    private void validarCodigoUnico(String codigoProcesso, Integer idProcessoAtual) {
        processoRepository.findByCodigoProcesso(codigoProcesso)
                .filter(existente -> !existente.getIdProcesso().equals(idProcessoAtual))
                .ifPresent(existente -> {
                    throw new ConflictException("Codigo do processo ja existe");
                });
    }

    public ProcessoCompletoResponseDto getProcessoCompleto(Integer idProcesso) {
        ProcessoCompletoResponseDto processoCompletoResponseDto = new ProcessoCompletoResponseDto();

        ProcessoEntity processo = processoRepository.findById(idProcesso)
                .orElseThrow(() -> new NotFoundException("Id do processo não encontrado"));

        List<ItemProcessoEntity> item = itemProcessoRepository.findByProcesso_IdProcesso(idProcesso);

        List<NotaFiscalEntity> notaFiscal = notaFiscalRepository.findByProcesso_IdProcesso(idProcesso);

        List<ProformaInvoiceEntity> proformaInvoice = proformaInvoiceRepository.findByProcesso_IdProcesso(idProcesso);

        processoCompletoResponseDto = processoCompletoResponseDto.builder()
                .processo(mapper.toResponse(processo))
                .item(itemProcessoMapper.toResponseList(item))
                .proformaInvoice(proformaInvoiceMapper.toResponseList(proformaInvoice))
                .notaFiscal(notaFiscalMapper.toResponseList(notaFiscal))
                .build();

        return processoCompletoResponseDto;


    }

}
