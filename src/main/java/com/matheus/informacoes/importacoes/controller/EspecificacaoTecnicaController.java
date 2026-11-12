package com.matheus.informacoes.importacoes.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springdoc.core.annotations.ParameterObject;
import com.matheus.informacoes.importacoes.dto.request.EspecificacaoTecnicaRequestDto;
import com.matheus.informacoes.importacoes.dto.response.EspecificacaoTecnicaResponseDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.service.EspecificacaoTecnicaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/v1/especificacaotecnica")
@RequiredArgsConstructor
@Validated

public class EspecificacaoTecnicaController {

    private final EspecificacaoTecnicaService  especificacaoTecnicaService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<EspecificacaoTecnicaResponseDto> getEspecificacoes(
            @ParameterObject @PageableDefault(size = 20, sort = "idEspecificacaoTecnica") Pageable pageable) {

        return especificacaoTecnicaService.getEspecificacaoTecnica(pageable);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public EspecificacaoTecnicaResponseDto getEspecificacaoTecnicaById(@PathVariable Integer id){
        return especificacaoTecnicaService.getEspecificacaoTecnicaById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Integer id) {
        especificacaoTecnicaService.deletar(id);
    }
}
