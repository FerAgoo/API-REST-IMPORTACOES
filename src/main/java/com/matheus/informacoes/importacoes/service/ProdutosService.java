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
                        .tipoForma(produtosDto.getTipo_forma())
                        .serie(produtosDto.getSerie())
                        .largura(produtosDto.getLargura())
                        .altura(produtosDto.getAltura())
                        .fabricante(fabricante)
                .build());
    }

    public List<ProdutosProjection> findAll(){
        return produtoRepository.findAllProdutos();
    }

    public ProdutosProjection findById(Integer id) throws NotFoundException {
       return produtoRepository.findByIdProduto(id)
               .orElseThrow(() -> new NotFoundException("Id do produto não encontrado"));
    }

    //public List<ProdutosProjection> findByFabricante(Integer id) throws NotFoundException {
     //   return produtoRepository.findByIdFabricante(id);
   // }
    public List<ProdutosResponseDto> listar(Integer idFabricante, String tipo, String codigoAtual) {
        Specification<ProdutosEntity> spec = ProdutoSpecification.comFiltros(idFabricante, tipo, codigoAtual);

        List<ProdutosEntity> produtos = produtoRepository.findAll(spec);

        return produtos.stream()
                .map(p -> ProdutosResponseDto.builder()
                        .idProduto(p.getIdProduto())
                        .codigoAtual(p.getCodigoAtual())
                        .nome(p.getNome())
                        .tipo(p.getTipo())
                        .tipoForma(p.getTipoForma()) // ajuste o getter conforme o nome real do campo na entidade
                        .serie(p.getSerie())
                        .largura(p.getLargura())
                        .altura(p.getAltura())
                        .nomeFabricante(p.getFabricante().getNome())
                        .build())
                .toList();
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
