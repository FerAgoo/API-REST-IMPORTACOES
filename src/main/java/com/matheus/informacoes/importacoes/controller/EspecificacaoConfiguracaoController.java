package com.matheus.informacoes.importacoes.controller;

import com.matheus.informacoes.importacoes.dto.request.EspecificacaoConfiguracaoRequestDto;
import com.matheus.informacoes.importacoes.dto.response.EspecificacoesConfiguracaoResponseDto;
import com.matheus.informacoes.importacoes.service.EspecificacaoConfiguracaoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/especificacaoconfiguracao")
@RequiredArgsConstructor
@Validated
public class EspecificacaoConfiguracaoController {

    private final EspecificacaoConfiguracaoService especificacaoConfiguracaoService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EspecificacoesConfiguracaoResponseDto criarEspecificacaoConfiguracao(@Validated @RequestBody EspecificacaoConfiguracaoRequestDto especificacaoConfiguracaoRequestDto){
        return especificacaoConfiguracaoService.criarEspecificacaoConfiguracao(especificacaoConfiguracaoRequestDto);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<EspecificacoesConfiguracaoResponseDto> listar(
            @RequestParam(value = "id_item", required = false) Integer idItem,
            @RequestParam(value = "serie", required = false) String serie,
            @RequestParam(value = "lote", required = false) String lote) {

        return especificacaoConfiguracaoService.listar(idItem, serie, lote);
    }
}
