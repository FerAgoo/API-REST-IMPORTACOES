package com.matheus.informacoes.importacoes.controller;

import com.matheus.informacoes.importacoes.database.model.ItemProcessoEntity;
import com.matheus.informacoes.importacoes.dto.ItemProcessoDto;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.service.ItemProcessoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/itemprocesso")
@RequiredArgsConstructor
@Validated
public class ItemProcessoController {

    private final ItemProcessoService itemProcessoService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void criaItemProcesso(@Validated @RequestBody ItemProcessoDto itemProcessoDto) throws NotFoundException {
        itemProcessoService.criarItemProcesso(itemProcessoDto);
    }
}
