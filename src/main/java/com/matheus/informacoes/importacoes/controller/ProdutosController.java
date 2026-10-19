package com.matheus.informacoes.importacoes.controller;


import com.matheus.informacoes.importacoes.dto.ProcessoDto;
import com.matheus.informacoes.importacoes.dto.ProdutosDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.service.ProcessoService;
import com.matheus.informacoes.importacoes.service.ProdutosService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/produtos")
@RequiredArgsConstructor
@Validated
public class ProdutosController {

    private final ProdutosService produtosService;


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void criarProduto(@Valid @RequestBody ProdutosDto produtosDto) throws BadRequestException, NotFoundException {
        produtosService.criarProduto(produtosDto);
    }


}
