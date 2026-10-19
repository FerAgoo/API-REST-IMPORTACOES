package com.matheus.informacoes.importacoes.controller;

import com.matheus.informacoes.importacoes.dto.ProformaInvoiceDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.service.ProcessoService;
import com.matheus.informacoes.importacoes.service.ProformaInvoiceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/proformainvoice")
@RequiredArgsConstructor
@Validated

public class ProformaInvoiceController {

    private final ProformaInvoiceService proformaInvoiceService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void criarProformaInvoice(@Valid @RequestBody ProformaInvoiceDto proformaInvoiceDto) throws NotFoundException, BadRequestException {
        proformaInvoiceService.criarProformaInvoice(proformaInvoiceDto);
    }
}
