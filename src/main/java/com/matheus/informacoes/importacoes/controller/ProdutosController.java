package com.matheus.informacoes.importacoes.controller;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springdoc.core.annotations.ParameterObject;
import com.matheus.informacoes.importacoes.dto.request.DatasheetRequestDto;
import com.matheus.informacoes.importacoes.dto.request.EspecificacaoTecnicaRequestDto;
import com.matheus.informacoes.importacoes.dto.request.ProdutosPatchRequestDto;
import com.matheus.informacoes.importacoes.dto.request.ProdutosRequestDto;
import com.matheus.informacoes.importacoes.dto.response.DatasheetResponseDto;
import com.matheus.informacoes.importacoes.dto.response.EspecificacaoTecnicaResponseDto;
import com.matheus.informacoes.importacoes.dto.response.ProdutosCompletoResponseDto;
import com.matheus.informacoes.importacoes.dto.response.ProdutosResponseDto;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.service.DatasheetService;
import com.matheus.informacoes.importacoes.service.EspecificacaoTecnicaService;
import com.matheus.informacoes.importacoes.service.ProdutosService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/v1/produtos")
@RequiredArgsConstructor
@Validated
public class ProdutosController {

    private final ProdutosService produtosService;
    private final EspecificacaoTecnicaService especificacaoTecnicaService;
    private final DatasheetService datasheetService;


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProdutosResponseDto criarProduto(@Valid @RequestBody ProdutosRequestDto produtosRequestDto){
       return produtosService.criarProduto(produtosRequestDto);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<ProdutosResponseDto> listar(
            @RequestParam(value = "id_fabricante", required = false) Integer idFabricante,
            @RequestParam(value = "tipo", required = false) String tipo,
            @RequestParam(value = "codigo_atual", required = false) String codigoAtual,
            @ParameterObject @PageableDefault(size = 20, sort = "idProduto") Pageable pageable) {

        return produtosService.listar(idFabricante, tipo, codigoAtual, pageable);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProdutosResponseDto findById(@PathVariable Integer id) throws NotFoundException {
        return produtosService.findById(id);
    }


    @GetMapping("/{id}/especificacao")
    @ResponseStatus(HttpStatus.OK)
    public EspecificacaoTecnicaResponseDto getEspecificacao(@PathVariable Integer id){
        return produtosService.getEspecificacaoTecnica(id);
    }

    @GetMapping("/{id}/datasheet")
    @ResponseStatus(HttpStatus.OK)
    public DatasheetResponseDto getDatasheet(@PathVariable Integer id){
        return produtosService.getDatasheet(id);
    }

    @GetMapping("/{id}/completo")
    @ResponseStatus(HttpStatus.OK)
    public ProdutosCompletoResponseDto getCompleto(@PathVariable Integer id){
        return produtosService.getCompleto(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProdutosResponseDto atualizarProduto(@PathVariable Integer id, @Valid @RequestBody ProdutosRequestDto produtosRequestDto){
        return produtosService.atualizar(id, produtosRequestDto);
    }

    @PatchMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProdutosResponseDto atualizarParcialmente(@PathVariable Integer id, @RequestBody ProdutosPatchRequestDto dto) {
        return produtosService.atualizarParcialmente(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Integer id) {
        produtosService.deletar(id);
    }

    @PutMapping("/{id}/especificacaotecnica")
    public EspecificacaoTecnicaResponseDto criarOuAtualizar(@PathVariable Integer id, @Valid @RequestBody EspecificacaoTecnicaRequestDto dto) {
        return especificacaoTecnicaService.criarOuAtualizar(id, dto);
    }

    @PutMapping("/{id}/datasheet")
    public DatasheetResponseDto criarOuAtualizar(@PathVariable Integer id, @Valid @RequestBody DatasheetRequestDto dto) {
        return datasheetService.criarOuAtualizar(id, dto);
    }
}
