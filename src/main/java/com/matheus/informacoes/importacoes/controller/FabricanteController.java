package com.matheus.informacoes.importacoes.controller;


import com.matheus.informacoes.importacoes.database.model.FabricanteEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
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
    public List<FabricanteEntity> findAll(){
        return fabricanteService.findAllFabricante();
    }
}
