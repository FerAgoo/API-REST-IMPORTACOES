package com.matheus.informacoes.importacoes.controller;

import com.matheus.informacoes.importacoes.dto.request.NotaFiscalRequestDto;
import com.matheus.informacoes.importacoes.dto.response.NotaFiscalResponseDto;
import com.matheus.informacoes.importacoes.service.NotaFiscalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/notafiscal")
@RequiredArgsConstructor
@Validated
public class NotaFiscalController {

    private final NotaFiscalService notaFiscalService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<NotaFiscalResponseDto> listar() {
        return notaFiscalService.listar();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public NotaFiscalResponseDto buscarPorId(@PathVariable Integer id) {
        return notaFiscalService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public NotaFiscalResponseDto atualizar(@PathVariable Integer id, @Valid @RequestBody NotaFiscalRequestDto dto) {
        return notaFiscalService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Integer id) {
        notaFiscalService.deletar(id);
    }
}
