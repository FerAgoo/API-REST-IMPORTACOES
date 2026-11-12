package com.matheus.informacoes.importacoes.controller;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springdoc.core.annotations.ParameterObject;
import com.matheus.informacoes.importacoes.dto.request.FabricanteRequestDto;
import com.matheus.informacoes.importacoes.dto.response.FabricanteResponseDto;
import com.matheus.informacoes.importacoes.dto.response.ProcessoResponseDto;
import com.matheus.informacoes.importacoes.dto.response.ProdutosResponseDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.service.ProdutosService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.matheus.informacoes.importacoes.service.FabricanteService;


import java.util.List;

@RestController
@RequestMapping("/v1/fabricante")
@RequiredArgsConstructor
@Validated
public class FabricanteController {

    private final FabricanteService fabricanteService;
    private final ProdutosService  produtoService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<FabricanteResponseDto> getAll(
            @ParameterObject @PageableDefault(size = 20, sort = "idFabricante") Pageable pageable) {

        return fabricanteService.findAllFabricante(pageable);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public FabricanteResponseDto findById(@PathVariable Integer id) throws NotFoundException {
        return fabricanteService.findByIdFabricante(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FabricanteResponseDto criarFabricante(@Valid @RequestBody FabricanteRequestDto fabricanteRequestDto) {
        return fabricanteService.criarFabricante(fabricanteRequestDto);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public FabricanteResponseDto atualizar(@PathVariable Integer id, @Valid @RequestBody FabricanteRequestDto fabricanteRequestDto){
        return fabricanteService.atualizar(id,fabricanteRequestDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarFabricante(@PathVariable Integer id){
        fabricanteService.deletar(id);
    }

    @GetMapping("/{id}/produtos")
    @ResponseStatus(HttpStatus.OK)
    public List<ProdutosResponseDto> getProdutosByFabricante(@PathVariable Integer id){
        return fabricanteService.getProdutosByFabricante(id);
    }

    @GetMapping("/{id}/processos")
    @ResponseStatus(HttpStatus.OK)
    public List<ProcessoResponseDto> getProcessosByFabricante(@PathVariable Integer id){
        return fabricanteService.getProcessosByFabricante(id);
    }

}

