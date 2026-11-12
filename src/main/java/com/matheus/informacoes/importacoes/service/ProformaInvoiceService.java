package com.matheus.informacoes.importacoes.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.matheus.informacoes.importacoes.database.model.ProcessoEntity;
import com.matheus.informacoes.importacoes.database.model.ProformaInvoiceEntity;
import com.matheus.informacoes.importacoes.database.repository.IProcessoRepository;
import com.matheus.informacoes.importacoes.database.repository.IProformaInvoiceRepository;
import com.matheus.informacoes.importacoes.dto.request.ProformaInvoiceRequestDto;
import com.matheus.informacoes.importacoes.dto.response.ProformaInvoiceResponseDto;
import com.matheus.informacoes.importacoes.exception.ConflictException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.mapper.ProformaInvoiceMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@AllArgsConstructor
@Transactional(readOnly = true)
public class ProformaInvoiceService {

    private final IProformaInvoiceRepository proformaInvoiceRepository;
    private final IProcessoRepository processoRepository;
    private final ProformaInvoiceMapper mapper;

    @Transactional
    public ProformaInvoiceResponseDto criarProformaInvoice(Integer idProcesso, ProformaInvoiceRequestDto proformaInvoiceRequestDto) {
        ProformaInvoiceEntity proformaInvoice = proformaInvoiceRepository.findByCodigo(proformaInvoiceRequestDto.getCodigo())
                .orElse(null);

        if (proformaInvoice != null) {
            throw new ConflictException("Já existe uma Proforma Invoice com esse Codigo");
        }

        ProcessoEntity processo = processoRepository.findById(idProcesso)
                .orElseThrow(() -> new NotFoundException("Processo não encontrado"));

        ProformaInvoiceEntity entity = mapper.toEntity(proformaInvoiceRequestDto);
        entity.setProcesso(processo);
        ProformaInvoiceEntity savedEntity = proformaInvoiceRepository.save(entity);
        return mapper.toResponse(savedEntity);
    }

    public Page<ProformaInvoiceResponseDto> listar(Pageable pageable) {
        return proformaInvoiceRepository.findAll(pageable).map(mapper::toResponse);
    }

    public ProformaInvoiceResponseDto buscarPorId(Integer id) {
        ProformaInvoiceEntity proformaInvoice = proformaInvoiceRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Proforma Invoice não encontrada"));

        return mapper.toResponse(proformaInvoice);
    }

    @Transactional
    public ProformaInvoiceResponseDto atualizar(Integer id, ProformaInvoiceRequestDto dto) {
        ProformaInvoiceEntity proformaInvoice = proformaInvoiceRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Proforma Invoice não encontrada"));

        validarCodigoUnico(dto.getCodigo(), id);

        mapper.updateEntity(dto, proformaInvoice);
        return mapper.toResponse(proformaInvoiceRepository.save(proformaInvoice));
    }

    @Transactional
    public void deletar(Integer id) {
        ProformaInvoiceEntity proformaInvoice = proformaInvoiceRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Proforma Invoice não encontrada"));

        proformaInvoiceRepository.delete(proformaInvoice);
    }

    private void validarCodigoUnico(String codigo, Integer idProformaAtual) {
        proformaInvoiceRepository.findByCodigo(codigo)
                .filter(existente -> !existente.getIdProforma().equals(idProformaAtual))
                .ifPresent(existente -> {
                    throw new ConflictException("Já existe uma Proforma Invoice com esse Codigo");
                });
    }
}
