package com.matheus.informacoes.importacoes.controller;

import com.matheus.informacoes.importacoes.dto.request.ProformaInvoiceRequestDto;
import com.matheus.informacoes.importacoes.dto.response.ProformaInvoiceResponseDto;
import com.matheus.informacoes.importacoes.service.ProformaInvoiceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/proformainvoice")
@RequiredArgsConstructor
@Validated

public class ProformaInvoiceController {

    private final ProformaInvoiceService proformaInvoiceService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProformaInvoiceResponseDto criarProformaInvoice(@Valid @RequestBody ProformaInvoiceRequestDto proformaInvoiceRequestDto) {
        return proformaInvoiceService.criarProformaInvoice(proformaInvoiceRequestDto);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProformaInvoiceResponseDto> listar() {
        return proformaInvoiceService.listar();
    }
}
