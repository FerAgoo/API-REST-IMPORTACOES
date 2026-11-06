package com.matheus.informacoes.importacoes.controller;

import com.matheus.informacoes.importacoes.dto.request.ItemProcessoRequestDto;
import com.matheus.informacoes.importacoes.dto.request.ProcessoPatchRequestDto;
import com.matheus.informacoes.importacoes.dto.request.ProcessoRequestDto;
import com.matheus.informacoes.importacoes.dto.response.*;
import com.matheus.informacoes.importacoes.service.ItemProcessoService;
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
    private final ItemProcessoService itemProcessoService;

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
    public List<ProcessoResponseDto> listar(
            @RequestParam(value = "id_Fabricante", required = false) Integer idFabricante,
            @RequestParam(value = "modal", required = false) String modal,
            @RequestParam(value = "trade", required = false) String trade) {

        return processoService.listar(idFabricante, modal, trade);
    }

    @GetMapping("/{id}/itens")
    @ResponseStatus(HttpStatus.OK)
    public List<ItemProcessoResponseDto> getItemProcessos(@PathVariable Integer id){
        return processoService.getItensProcesso(id);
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
    public ProcessoResponseDto atualizarProcesso(@PathVariable Integer id, @RequestBody ProcessoRequestDto processoRequestDto) {
        return processoService.atualizar(processoRequestDto, id);
    }
}
