package com.matheus.informacoes.importacoes.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springdoc.core.annotations.ParameterObject;
import com.matheus.informacoes.importacoes.dto.request.EspecificacaoConfiguracaoRequestDto;
import com.matheus.informacoes.importacoes.dto.response.EspecificacoesConfiguracaoResponseDto;
import com.matheus.informacoes.importacoes.service.EspecificacaoConfiguracaoService;
import jakarta.validation.Valid;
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

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<EspecificacoesConfiguracaoResponseDto> listar(
            @RequestParam(value = "id_item", required = false) Integer idItem,
            @RequestParam(value = "serie", required = false) String serie,
            @RequestParam(value = "lote", required = false) String lote,
            @ParameterObject @PageableDefault(size = 20, sort = "idEspecificacoesConfiguracao") Pageable pageable) {

        return especificacaoConfiguracaoService.listar(idItem, serie, lote, pageable);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public EspecificacoesConfiguracaoResponseDto buscarPorId(@PathVariable Integer id) {
        return especificacaoConfiguracaoService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public EspecificacoesConfiguracaoResponseDto atualizar(@PathVariable Integer id, @Valid @RequestBody EspecificacaoConfiguracaoRequestDto dto) {
        return especificacaoConfiguracaoService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Integer id) {
        especificacaoConfiguracaoService.deletar(id);
    }
}
