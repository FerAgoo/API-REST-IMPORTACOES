package com.matheus.informacoes.importacoes.controller;


import com.matheus.informacoes.importacoes.database.model.FabricanteEntity;
import com.matheus.informacoes.importacoes.dto.FabricanteDto;
import com.matheus.informacoes.importacoes.dto.FabricanteProjection;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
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

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<FabricanteProjection> getAll(){
        return fabricanteService.getAllFabricante();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void criarFabricante(@Valid @RequestBody FabricanteDto fabricanteDto) throws BadRequestException{
        fabricanteService.criarFabricante(fabricanteDto);
    }
}

