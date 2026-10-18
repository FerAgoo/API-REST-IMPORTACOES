package com.matheus.informacoes.importacoes.controller;


import com.matheus.informacoes.importacoes.database.model.FabricanteEntity;
import com.matheus.informacoes.importacoes.database.model.ProcessoEntity;
import com.matheus.informacoes.importacoes.dto.FabricanteDto;
import com.matheus.informacoes.importacoes.dto.ProcessoDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.service.FabricanteService;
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
    public ProcessoEntity getProcessoByCodigo(@PathVariable String codigoProcesso) throws NotFoundException {
        return processoService.getProcessoByCodigo(codigoProcesso);
    }
}

