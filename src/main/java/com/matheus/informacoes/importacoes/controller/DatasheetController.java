package com.matheus.informacoes.importacoes.controller;

import com.matheus.informacoes.importacoes.dto.request.DatasheetRequestDto;
import com.matheus.informacoes.importacoes.dto.response.DatasheetResponseDto;
import com.matheus.informacoes.importacoes.service.DatasheetService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/datasheet")
@Validated
public class DatasheetController {

    private final  DatasheetService datasheetService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<DatasheetResponseDto> getDatasheets(){
        return datasheetService.getDatasheet();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public DatasheetResponseDto getDatasheetById(@PathVariable Integer id){
        return datasheetService.getDatasheetById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Integer id) {
        datasheetService.deletar(id);
    }

}
