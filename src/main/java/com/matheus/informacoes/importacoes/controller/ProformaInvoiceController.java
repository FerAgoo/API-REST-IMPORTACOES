package com.matheus.informacoes.importacoes.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springdoc.core.annotations.ParameterObject;
import com.matheus.informacoes.importacoes.dto.request.ProformaInvoiceRequestDto;
import com.matheus.informacoes.importacoes.dto.response.ProformaInvoiceResponseDto;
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

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<ProformaInvoiceResponseDto> listar(
            @ParameterObject @PageableDefault(size = 20, sort = "idProforma") Pageable pageable) {

        return proformaInvoiceService.listar(pageable);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProformaInvoiceResponseDto buscarPorId(@PathVariable Integer id) {
        return proformaInvoiceService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProformaInvoiceResponseDto atualizar(@PathVariable Integer id, @Valid @RequestBody ProformaInvoiceRequestDto dto) {
        return proformaInvoiceService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Integer id) {
        proformaInvoiceService.deletar(id);
    }
}
