package com.matheus.informacoes.importacoes.service;

import com.matheus.informacoes.importacoes.database.model.ProcessoEntity;
import com.matheus.informacoes.importacoes.database.model.ProformaInvoiceEntity;
import com.matheus.informacoes.importacoes.database.repository.IProcessoRepository;
import com.matheus.informacoes.importacoes.database.repository.IProformaInvoiceRepository;
import com.matheus.informacoes.importacoes.dto.request.ProformaInvoiceDto;
import com.matheus.informacoes.importacoes.dto.response.ProformaInvoiceResponseDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.ConflictException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.mapper.ProformaInvoiceMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ProformaInvoiceService {

    private final IProformaInvoiceRepository proformaInvoiceRepository;
    private final IProcessoRepository processoRepository;
    private final ProformaInvoiceMapper mapper;

    public ProformaInvoiceResponseDto criarProformaInvoice(ProformaInvoiceDto proformaInvoiceDto) throws BadRequestException, NotFoundException {
        ProformaInvoiceEntity proformaInvoice = proformaInvoiceRepository.findByCodigo(proformaInvoiceDto.getCodigo())
                .orElse(null);

        if (proformaInvoice != null) {
            throw new ConflictException("Já existe uma Proforma Invoice com esse Codigo");
        }

        ProcessoEntity processo = processoRepository.findById(proformaInvoiceDto.getIdProcesso())
                .orElseThrow(() -> new NotFoundException("Processo não encontrado"));

        ProformaInvoiceEntity entity = mapper.toEntity(proformaInvoiceDto);
        entity.setProcesso(processo);
        ProformaInvoiceEntity savedEntity = proformaInvoiceRepository.save(entity);
        return mapper.toResponse(savedEntity);
    }
}
