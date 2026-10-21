package com.matheus.informacoes.importacoes.service;

import com.matheus.informacoes.importacoes.database.model.ProcessoEntity;
import com.matheus.informacoes.importacoes.database.model.ProformaInvoiceEntity;
import com.matheus.informacoes.importacoes.database.repository.IProcessoRepository;
import com.matheus.informacoes.importacoes.database.repository.IProformaInvoiceRepository;
import com.matheus.informacoes.importacoes.dto.request.ProformaInvoiceDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ProformaInvoiceService {

    private final IProformaInvoiceRepository proformaInvoiceRepository;
    private final IProcessoRepository processoRepository;

    public void criarProformaInvoice(ProformaInvoiceDto proformaInvoiceDto) throws BadRequestException, NotFoundException {
        ProformaInvoiceEntity proformaInvoice = proformaInvoiceRepository.findByCodigo(proformaInvoiceDto.getCodigo())
                .orElse(null);

        if (proformaInvoice != null) {
            throw new BadRequestException("Já existe uma Proforma Invoice com esse Codigo");
        }

        ProcessoEntity processo = processoRepository.findById(proformaInvoiceDto.getIdProcesso())
                .orElseThrow(() -> new NotFoundException("Processo não encontrado"));


        proformaInvoiceRepository.save(ProformaInvoiceEntity.builder()
                        .codigo(proformaInvoiceDto.getCodigo())
                        .invoice(proformaInvoiceDto.getInvoice())
                        .processo(processo)
                        .build());
    }
}
