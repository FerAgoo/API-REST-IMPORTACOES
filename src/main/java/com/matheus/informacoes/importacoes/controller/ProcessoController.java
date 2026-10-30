package com.matheus.informacoes.importacoes.controller;


import com.matheus.informacoes.importacoes.dto.projection.ItemProcessoProjection;
import com.matheus.informacoes.importacoes.dto.projection.NotaFiscalProjection;
import com.matheus.informacoes.importacoes.dto.projection.ProformaInvoiceProjection;
import com.matheus.informacoes.importacoes.dto.request.ProcessoRequestDto;
import com.matheus.informacoes.importacoes.dto.response.ProcessoResponseDto;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.service.ProcessoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/processo")
@RequiredArgsConstructor
@Validated
public class ProcessoController {

    private final ProcessoService processoService;


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProcessoResponseDto criarProcesso(@Valid @RequestBody ProcessoRequestDto processoRequestDto) {
        return processoService.criarProcesso(processoRequestDto);
    }

    @GetMapping("/{codigoProcesso}")
    @ResponseStatus(HttpStatus.OK)
    public ProcessoResponseDto getProcessoByCodigo(@PathVariable String codigoProcesso) {
        return processoService.getProcessoByCodigo(codigoProcesso);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProcessoResponseDto> getAllProcessos() {
        return processoService.getAllProcessos();
    }

    @GetMapping("/{id}/itens")
    @ResponseStatus(HttpStatus.OK)
    public List<ItemProcessoProjection> getItemProcessos(@PathVariable Integer id) throws NotFoundException {
        return processoService.getItensProcesso(id);
    }

    @GetMapping("/{id}/invoice")
    @ResponseStatus(HttpStatus.OK)
    public List<ProformaInvoiceProjection> getProformaInvoice(@PathVariable Integer id) throws NotFoundException {
        return processoService.getProformas(id);
    }

    @GetMapping("/{id}/notafiscal")
    @ResponseStatus(HttpStatus.OK)
    public List<NotaFiscalProjection> getNotafiscal(@PathVariable Integer id) throws NotFoundException {
        return processoService.getNotas(id);
    }
}
