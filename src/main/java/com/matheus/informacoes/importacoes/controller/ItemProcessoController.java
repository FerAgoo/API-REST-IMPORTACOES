package com.matheus.informacoes.importacoes.controller;

import com.matheus.informacoes.importacoes.dto.request.ItemProcessoRequestDto;
import com.matheus.informacoes.importacoes.dto.response.ItemProcessoResponseDto;
import com.matheus.informacoes.importacoes.service.ItemProcessoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/itemprocesso")
@RequiredArgsConstructor
@Validated
public class ItemProcessoController {

    private final ItemProcessoService itemProcessoService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ItemProcessoResponseDto criarItemProcesso(@Validated @RequestBody ItemProcessoRequestDto itemProcessoRequestDto) {
        return itemProcessoService.criarItemProcesso(itemProcessoRequestDto);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ItemProcessoResponseDto> listar(
            @RequestParam(value = "id_processo", required = false) Integer idProcesso,
            @RequestParam(value = "id_produto", required = false) Integer idProduto) {

        return itemProcessoService.listar(idProcesso, idProduto);
    }
}
