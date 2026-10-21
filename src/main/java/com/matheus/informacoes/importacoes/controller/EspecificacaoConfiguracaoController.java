package com.matheus.informacoes.importacoes.controller;

import com.matheus.informacoes.importacoes.dto.request.EspecificacaoConfiguracaoDto;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.service.EspecificacaoConfiguracaoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/especificacaoconfiguracao")
@RequiredArgsConstructor
@Validated
public class EspecificacaoConfiguracaoController {

    private final EspecificacaoConfiguracaoService especificacaoConfiguracaoService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void criarEspecificacaoConfiguracao(@Validated @RequestBody EspecificacaoConfiguracaoDto especificacaoConfiguracaoDto) throws NotFoundException {
        especificacaoConfiguracaoService.criarEspecificacaoConfiguracao(especificacaoConfiguracaoDto);
    }
}
