package com.matheus.informacoes.importacoes.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springdoc.core.annotations.ParameterObject;
import com.matheus.informacoes.importacoes.dto.request.EspecificacaoConfiguracaoRequestDto;
import com.matheus.informacoes.importacoes.dto.request.ItemProcessoRequestDto;
import com.matheus.informacoes.importacoes.dto.response.EspecificacoesConfiguracaoResponseDto;
import com.matheus.informacoes.importacoes.dto.response.ItemProcessoResponseDto;
import com.matheus.informacoes.importacoes.service.EspecificacaoConfiguracaoService;
import com.matheus.informacoes.importacoes.service.ItemProcessoService;
import jakarta.validation.Valid;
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
    private final EspecificacaoConfiguracaoService especificacaoConfiguracaoService;

    @PostMapping("/{id}/rastreios")
    @ResponseStatus(HttpStatus.CREATED)
    public EspecificacoesConfiguracaoResponseDto criarRastreio(@PathVariable Integer id, @Valid @RequestBody EspecificacaoConfiguracaoRequestDto dto) {
        return especificacaoConfiguracaoService.criarEspecificacaoConfiguracao(id, dto);
    }

    @GetMapping("/{id}/rastreios")
    @ResponseStatus(HttpStatus.OK)
    public List<EspecificacoesConfiguracaoResponseDto> listarRastreios(@PathVariable Integer id) {
        return especificacaoConfiguracaoService.listarPorItem(id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<ItemProcessoResponseDto> listar(
            @RequestParam(value = "id_processo", required = false) Integer idProcesso,
            @RequestParam(value = "id_produto", required = false) Integer idProduto,
            @ParameterObject @PageableDefault(size = 20, sort = "iditem") Pageable pageable) {

        return itemProcessoService.listar(idProcesso, idProduto, pageable);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ItemProcessoResponseDto buscarPorId(@PathVariable Integer id) {
        return itemProcessoService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ItemProcessoResponseDto atualizar(@PathVariable Integer id, @Valid @RequestBody ItemProcessoRequestDto dto) {
        return itemProcessoService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Integer id) {
        itemProcessoService.deletar(id);
    }
}
