package com.matheus.informacoes.importacoes.service;

import com.matheus.informacoes.importacoes.database.model.EspecificacaoTecnicaEntity;
import com.matheus.informacoes.importacoes.database.model.FabricanteEntity;
import com.matheus.informacoes.importacoes.database.model.ProdutosEntity;
import com.matheus.informacoes.importacoes.database.repository.IDatasheetRepository;
import com.matheus.informacoes.importacoes.database.repository.IEspecificacaoTecnicaRepository;
import com.matheus.informacoes.importacoes.database.repository.IFabricanteRepository;
import com.matheus.informacoes.importacoes.database.repository.IProdutoRepository;
import com.matheus.informacoes.importacoes.database.specification.ProdutoSpecification;
import com.matheus.informacoes.importacoes.dto.projection.DatasheetProjection;
import com.matheus.informacoes.importacoes.dto.projection.EspecificacaoTecnicaProjection;
import com.matheus.informacoes.importacoes.dto.projection.ProdutosProjection;
import com.matheus.informacoes.importacoes.dto.request.ProdutosDto;
import com.matheus.informacoes.importacoes.dto.response.ProdutosResponseDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.mapper.ProdutosMapper;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProdutosService {

    private final IProdutoRepository produtoRepository;
    private final IFabricanteRepository fabricanteRepository;
    private final IEspecificacaoTecnicaRepository especificacaoTecnicaRepository;
    private final IDatasheetRepository datasheetRepository;
    private final ProdutosMapper mapper;

    public ProdutosResponseDto criarProduto(ProdutosDto produtosDto) {
        FabricanteEntity fabricante = fabricanteRepository.findById(produtosDto.getId_fabricante())
                .orElseThrow(() -> new NotFoundException("Fabricante nao encontrado"));

        ProdutosEntity produtoEntity = produtoRepository.findByCodigoAtual(produtosDto.getCodigoAtual())
                .orElse(null);

        if (produtoEntity != null) {
            throw new BadRequestException("Codigo do produto já existente");
        }

        ProdutosEntity entity = mapper.toEntity(produtosDto);
        ProdutosEntity savedEntity = produtoRepository.save(entity);
        return mapper.toResponse(savedEntity);

    }

    public ProdutosResponseDto findById(Integer id) {
        return mapper.toResponse(produtoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("O id informado não existe")));
    }

    public List<ProdutosResponseDto> listar(Integer idFabricante, String tipo, String codigoAtual) {
        Specification<ProdutosEntity> spec = ProdutoSpecification.comFiltros(idFabricante, tipo, codigoAtual);

        List<ProdutosEntity> produtos = produtoRepository.findAll(spec);

        return mapper.toResponseList(produtos);
    }
    public EspecificacaoTecnicaProjection getEspecificacaoTecnica(Integer id) throws NotFoundException {
        ProdutosEntity produto = produtoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Produto não existente"));

        EspecificacaoTecnicaProjection especificacaoTecnica = especificacaoTecnicaRepository.findProjectedByProdutos(produto.getIdProduto())
                .orElseThrow(() -> new NotFoundException("O produto não tem especificação técinica cadastrada"));

        return especificacaoTecnica;
    }

    public DatasheetProjection getDatasheet(Integer id) throws NotFoundException {
        ProdutosEntity produto = produtoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Produto não existente"));

        DatasheetProjection datasheet = datasheetRepository.findProjectedByProdutos(produto.getIdProduto())
                .orElseThrow(() -> new NotFoundException("O produto não possui Datasheet cadastrado"));

        return datasheet;
    }
}
