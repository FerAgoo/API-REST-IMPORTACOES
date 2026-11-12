package com.matheus.informacoes.importacoes.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springdoc.core.annotations.ParameterObject;
import com.matheus.informacoes.importacoes.database.model.StatusProcesso;
import com.matheus.informacoes.importacoes.dto.request.ItemProcessoRequestDto;
import com.matheus.informacoes.importacoes.dto.request.NotaFiscalRequestDto;
import com.matheus.informacoes.importacoes.dto.request.ProcessoFiltro;
import com.matheus.informacoes.importacoes.dto.request.ProcessoPatchRequestDto;
import com.matheus.informacoes.importacoes.dto.request.ProcessoRequestDto;
import com.matheus.informacoes.importacoes.dto.request.ProformaInvoiceRequestDto;
import com.matheus.informacoes.importacoes.dto.response.*;
import com.matheus.informacoes.importacoes.service.ItemProcessoService;
import com.matheus.informacoes.importacoes.service.NotaFiscalService;
import com.matheus.informacoes.importacoes.service.ProcessoService;
import com.matheus.informacoes.importacoes.service.ProformaInvoiceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/v1/processo")
@RequiredArgsConstructor
@Validated
public class ProcessoController {

    private final ProcessoService processoService;
    private final ItemProcessoService itemProcessoService;
    private final ProformaInvoiceService proformaInvoiceService;
    private final NotaFiscalService notaFiscalService;

    @PostMapping("/{id}/itens")
    @ResponseStatus(HttpStatus.CREATED)
    public ItemProcessoResponseDto criarItem(@PathVariable Integer id, @Valid @RequestBody ItemProcessoRequestDto dto) {
        return itemProcessoService.criarItemProcesso(id, dto);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProcessoResponseDto criarProcesso(@Valid @RequestBody ProcessoRequestDto processoRequestDto) {
        return processoService.criarProcesso(processoRequestDto);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProcessoResponseDto getProcessoById(@PathVariable Integer id) {
        return processoService.getProcessoById(id);
    }

    @GetMapping("/codigo/{codigoProcesso}")
    @ResponseStatus(HttpStatus.OK)
    public ProcessoResponseDto getProcessoByCodigo(@PathVariable String codigoProcesso) {
        return processoService.getProcessoByCodigo(codigoProcesso);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<ProcessoResponseDto> listar(
            @RequestParam(value = "id_Fabricante", required = false) Integer idFabricante,
            @RequestParam(value = "modal", required = false) String modal,
            @RequestParam(value = "trade", required = false) String trade,
            @RequestParam(value = "status", required = false) StatusProcesso status,
            @RequestParam(value = "chegada_de", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate chegadaDe,
            @RequestParam(value = "chegada_ate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate chegadaAte,
            @ParameterObject @PageableDefault(size = 20, sort = "idProcesso") Pageable pageable) {

        ProcessoFiltro filtro = new ProcessoFiltro(idFabricante, modal, trade, status, chegadaDe, chegadaAte);
        return processoService.listar(filtro, pageable);
    }

    @GetMapping("/{id}/itens")
    @ResponseStatus(HttpStatus.OK)
    public List<ItemProcessoResponseDto> getItemProcessos(@PathVariable Integer id){
        return processoService.getItensProcesso(id);
    }

    @PostMapping("/{id}/invoice")
    @ResponseStatus(HttpStatus.CREATED)
    public ProformaInvoiceResponseDto criarProformaInvoice(@PathVariable Integer id, @Valid @RequestBody ProformaInvoiceRequestDto dto) {
        return proformaInvoiceService.criarProformaInvoice(id, dto);
    }

    @GetMapping("/{id}/invoice")
    @ResponseStatus(HttpStatus.OK)
    public List<ProformaInvoiceResponseDto> getProformaInvoice(@PathVariable Integer id) {
        return processoService.getProformas(id);
    }

    @GetMapping("/{id}/completo")
    @ResponseStatus(HttpStatus.OK)
    public ProcessoCompletoResponseDto getProcessoCompleto(@PathVariable Integer id) {
        return processoService.getProcessoCompleto(id);
    }

    @PostMapping("/{id}/notafiscal")
    @ResponseStatus(HttpStatus.CREATED)
    public NotaFiscalResponseDto criarNotaFiscal(@PathVariable Integer id, @Valid @RequestBody NotaFiscalRequestDto dto) {
        return notaFiscalService.criarNotaFiscal(id, dto);
    }

    @GetMapping("/{id}/notafiscal")
    @ResponseStatus(HttpStatus.OK)
    public List<NotaFiscalResponseDto> getNotafiscal(@PathVariable Integer id){
        return processoService.getNotas(id);
    }

    @PatchMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProcessoResponseDto atualizarParcialmente(@PathVariable Integer id, @RequestBody ProcessoPatchRequestDto dto) {
        return processoService.atualizarParcialmente(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Integer id) {
        processoService.deletar(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProcessoResponseDto atualizarProcesso(@PathVariable Integer id, @Valid @RequestBody ProcessoRequestDto processoRequestDto) {
        return processoService.atualizar(processoRequestDto, id);
    }
}
