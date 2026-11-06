package com.matheus.informacoes.importacoes.controller;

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

import java.util.List;

@RestController
@RequestMapping("/v1/especificacaotecnica")
@RequiredArgsConstructor
@Validated

public class EspecificacaoTecnicaController {

    private final EspecificacaoTecnicaService  especificacaoTecnicaService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<EspecificacaoTecnicaResponseDto> getEspecificacoes() {
        return especificacaoTecnicaService.getEspecificacaoTecnica();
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
