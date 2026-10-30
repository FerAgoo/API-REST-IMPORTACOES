package com.matheus.informacoes.importacoes.controller;

import com.matheus.informacoes.importacoes.dto.request.DatasheetDto;
import com.matheus.informacoes.importacoes.dto.response.DatasheetResponseDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.service.DatasheetService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/datasheet")
@Validated
public class DatasheetController {

    private final DatasheetService datasheetService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DatasheetResponseDto criarDatasheet(@Valid @RequestBody DatasheetDto datasheetDto) {
        return datasheetService.criarDatasheet(datasheetDto);
    }

}
