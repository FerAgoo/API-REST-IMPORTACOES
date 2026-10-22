package com.matheus.informacoes.importacoes.controller;


import com.matheus.informacoes.importacoes.database.model.EspecificacaoTecnicaEntity;
import com.matheus.informacoes.importacoes.database.model.ProdutosEntity;
import com.matheus.informacoes.importacoes.dto.projection.DatasheetProjection;
import com.matheus.informacoes.importacoes.dto.projection.EspecificacaoTecnicaProjection;
import com.matheus.informacoes.importacoes.dto.projection.ProdutosProjection;
import com.matheus.informacoes.importacoes.dto.request.ProdutosDto;
import com.matheus.informacoes.importacoes.dto.response.ProdutosResponseDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.service.ProdutosService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    //@GetMapping
    //@ResponseStatus(HttpStatus.OK)
    //public List<ProdutosProjection> findAll() {
       // return produtosService.findAll();
    //}

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProdutosProjection findById(@PathVariable Integer id) throws NotFoundException {
        return produtosService.findById(id);
    }
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProdutosResponseDto> listar(
            @RequestParam(value = "id_fabricante", required = false) Integer idFabricante,
            @RequestParam(value = "tipo", required = false) String tipo,
            @RequestParam(value = "codigo_atual", required = false) String codigoAtual) {

        return produtosService.listar(idFabricante, tipo, codigoAtual);
    }

    //@GetMapping(params = {"id_fabricante","tipo"})
    //@ResponseStatus(HttpStatus.OK)
    //public List<ProdutosProjection> findByFabricante(@RequestParam(value = "id_fabricante", required = true)Integer id) throws NotFoundException {
      // return produtosService.findByFabricante(id);
    //}

    @GetMapping("/{id}/especificacao")
    @ResponseStatus(HttpStatus.OK)
    public EspecificacaoTecnicaProjection getEspecificacao(@PathVariable Integer id) throws NotFoundException {
        return produtosService.getEspecificacaoTecnica(id);
    }

    @GetMapping("/{id}/datasheet")
    @ResponseStatus(HttpStatus.OK)
    public DatasheetProjection getDatasheet(@PathVariable Integer id) throws NotFoundException {
        return produtosService.getDatasheet(id);
    }


}
