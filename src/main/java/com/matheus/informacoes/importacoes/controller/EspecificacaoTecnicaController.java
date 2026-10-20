package com.matheus.informacoes.importacoes.controller;

import com.matheus.informacoes.importacoes.database.model.EspecificacaoTecnicaEntity;
import com.matheus.informacoes.importacoes.dto.EspecificacaoTecnicaDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.service.EspecificacaoTecnicaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/especificacaotecnica")
@RequiredArgsConstructor
@Validated

public class EspecificacaoTecnicaController {

    private final EspecificacaoTecnicaService  especificacaoTecnicaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void criarEspecificacaoTecnica(@Valid @RequestBody EspecificacaoTecnicaDto especificacaoTecnicaDto) throws NotFoundException, BadRequestException {
        especificacaoTecnicaService.criarEspecificacaoTecnica(especificacaoTecnicaDto);
    }
}
