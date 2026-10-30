package com.matheus.informacoes.importacoes.controller;

import com.matheus.informacoes.importacoes.dto.request.NotaFiscalDto;
import com.matheus.informacoes.importacoes.dto.response.NotaFiscalResponseDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.service.NotaFiscalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/notafiscal")
@RequiredArgsConstructor
@Validated
public class NotaFiscalController {

    private final NotaFiscalService notaFiscalService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public NotaFiscalResponseDto criarNotaFiscal(@Valid @RequestBody NotaFiscalDto notaFiscalDto){
        return notaFiscalService.criarNotaFiscal(notaFiscalDto);
    }
}
