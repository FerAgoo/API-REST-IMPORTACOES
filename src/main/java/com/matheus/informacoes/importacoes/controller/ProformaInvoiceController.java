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

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProformaInvoiceResponseDto> listar() {
        return proformaInvoiceService.listar();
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
