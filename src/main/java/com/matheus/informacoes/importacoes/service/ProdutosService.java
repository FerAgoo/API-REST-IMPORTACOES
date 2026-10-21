package com.matheus.informacoes.importacoes.service;

import com.matheus.informacoes.importacoes.database.model.FabricanteEntity;
import com.matheus.informacoes.importacoes.database.model.ProdutosEntity;
import com.matheus.informacoes.importacoes.database.repository.IFabricanteRepository;
import com.matheus.informacoes.importacoes.database.repository.IProdutoRepository;
import com.matheus.informacoes.importacoes.dto.request.ProdutosDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ProdutosService {

    private final IProdutoRepository produtoRepository;
    private final IFabricanteRepository fabricanteRepository;

    public void criarProduto(ProdutosDto produtosDto) throws BadRequestException, NotFoundException {
        FabricanteEntity fabricante = fabricanteRepository.findById(produtosDto.getId_fabricante())
                .orElseThrow(() -> new NotFoundException("Fabricante nao encontrado"));

        ProdutosEntity produtoEntity = produtoRepository.findByCodigoAtual(produtosDto.getCodigoAtual())
                .orElse(null);

        if (produtoEntity != null) {
            throw new BadRequestException("Codigo do produto já existente");
        }

        produtoRepository.save(ProdutosEntity.builder()
                        .codigoAtual(produtosDto.getCodigoAtual())
                        .nome(produtosDto.getNome())
                        .tipo(produtosDto.getTipo())
                        .tipo_forma(produtosDto.getTipo_forma())
                        .serie(produtosDto.getSerie())
                        .largura(produtosDto.getLargura())
                        .altura(produtosDto.getAltura())
                        .fabricante(fabricante)
                .build());
    }
}
