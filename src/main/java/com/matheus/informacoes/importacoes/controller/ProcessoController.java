package com.matheus.informacoes.importacoes.controller;


import com.matheus.informacoes.importacoes.dto.projection.ItemProcessoProjection;
import com.matheus.informacoes.importacoes.dto.projection.NotaFiscalProjection;
import com.matheus.informacoes.importacoes.dto.projection.ProcessoProjection;
import com.matheus.informacoes.importacoes.dto.projection.ProformaInvoiceProjection;
import com.matheus.informacoes.importacoes.dto.request.ProcessoDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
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
    public void criarProcesso(@Valid @RequestBody ProcessoDto processoDto) throws BadRequestException, NotFoundException {
        processoService.criarProcesso(processoDto);
    }

    @GetMapping("/{codigoProcesso}")
    @ResponseStatus(HttpStatus.OK)
    public ProcessoDto getProcessoByCodigo(@PathVariable String codigoProcesso) throws NotFoundException {
        return processoService.getProcessoByCodigo(codigoProcesso);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProcessoProjection> getAllProcessos() {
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
