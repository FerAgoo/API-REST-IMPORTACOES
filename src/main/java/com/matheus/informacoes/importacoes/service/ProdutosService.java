package com.matheus.informacoes.importacoes.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.matheus.informacoes.importacoes.database.model.DatasheetEntity;
import com.matheus.informacoes.importacoes.database.model.EspecificacaoTecnicaEntity;
import com.matheus.informacoes.importacoes.database.model.FabricanteEntity;
import com.matheus.informacoes.importacoes.database.model.ProdutosEntity;
import com.matheus.informacoes.importacoes.database.repository.IDatasheetRepository;
import com.matheus.informacoes.importacoes.database.repository.IEspecificacaoTecnicaRepository;
import com.matheus.informacoes.importacoes.database.repository.IFabricanteRepository;
import com.matheus.informacoes.importacoes.database.repository.IProdutoRepository;
import com.matheus.informacoes.importacoes.database.specification.ProdutoSpecification;
import com.matheus.informacoes.importacoes.dto.request.ProdutosPatchRequestDto;
import com.matheus.informacoes.importacoes.dto.request.ProdutosRequestDto;
import com.matheus.informacoes.importacoes.dto.response.DatasheetResponseDto;
import com.matheus.informacoes.importacoes.dto.response.EspecificacaoTecnicaResponseDto;
import com.matheus.informacoes.importacoes.dto.response.ProdutosCompletoResponseDto;
import com.matheus.informacoes.importacoes.dto.response.ProdutosResponseDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.ConflictException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.mapper.DatasheetMapper;
import com.matheus.informacoes.importacoes.mapper.EspecificacaoTecnicaMapper;
import com.matheus.informacoes.importacoes.mapper.ProdutosMapper;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@AllArgsConstructor
@Transactional(readOnly = true)
public class ProdutosService {

    private final IProdutoRepository produtoRepository;
    private final IFabricanteRepository fabricanteRepository;
    private final IEspecificacaoTecnicaRepository especificacaoTecnicaRepository;
    private final IDatasheetRepository datasheetRepository;
    private final ProdutosMapper mapper;
    private final EspecificacaoTecnicaMapper especificacaoTecnicaMapper;
    private final DatasheetMapper datasheetMapper;

    @Transactional
    public ProdutosResponseDto criarProduto(ProdutosRequestDto produtosRequestDto) {
        FabricanteEntity fabricante = fabricanteRepository.findById(produtosRequestDto.getId_fabricante())
                .orElseThrow(() -> new NotFoundException("Fabricante nao encontrado"));

        ProdutosEntity produtoEntity = produtoRepository.findByCodigoAtual(produtosRequestDto.getCodigoAtual())
                .orElse(null);

        if (produtoEntity != null) {
            throw new ConflictException("Codigo do produto já existente");
        }

        ProdutosEntity entity = mapper.toEntity(produtosRequestDto);
        entity.setFabricante(fabricante);
        ProdutosEntity savedEntity = produtoRepository.save(entity);
        return mapper.toResponse(savedEntity);

    }

    public ProdutosResponseDto findById(Integer id) {
        return mapper.toResponse(produtoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("O id informado não existe")));
    }

    public Page<ProdutosResponseDto> listar(Integer idFabricante, String tipo, String codigoAtual, Pageable pageable) {
        Specification<ProdutosEntity> spec = ProdutoSpecification.comFiltros(idFabricante, tipo, codigoAtual);

        return produtoRepository.findAll(spec, pageable).map(mapper::toResponse);
    }
    public EspecificacaoTecnicaResponseDto getEspecificacaoTecnica(Integer id){
        ProdutosEntity produto = produtoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Produto não existente"));

        EspecificacaoTecnicaEntity especificacaoTecnica = especificacaoTecnicaRepository.findByProdutos_IdProduto(produto.getIdProduto())
                .orElseThrow(() -> new NotFoundException("O produto não tem especificação técinica cadastrada"));

        return especificacaoTecnicaMapper.toResponse(especificacaoTecnica);
    }

    public DatasheetResponseDto getDatasheet(Integer id) {
        ProdutosEntity produto = produtoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Produto não existente"));

        DatasheetEntity datasheet = datasheetRepository.findByProdutos_IdProduto(produto.getIdProduto())
                .orElseThrow(() -> new NotFoundException("O produto não possui Datasheet cadastrado"));

        return datasheetMapper.toResponse(datasheet);
    }

    public ProdutosCompletoResponseDto getCompleto(Integer id) {
        ProdutosEntity produto = produtoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Produto não existente"));

        DatasheetEntity datasheet = datasheetRepository.findByProdutos_IdProduto(produto.getIdProduto())
                .orElse(null);

        EspecificacaoTecnicaEntity especificacaoTecnica = especificacaoTecnicaRepository.findByProdutos_IdProduto(produto.getIdProduto())
                .orElse(null);

            ProdutosCompletoResponseDto completo = ProdutosCompletoResponseDto.builder()
                .produtos(mapper.toResponse(produto))
                .datasheet(datasheetMapper.toResponse(datasheet))
                .especificacaoTecnica(especificacaoTecnicaMapper.toResponse(especificacaoTecnica))
                .build();

            return completo;
    }

    @Transactional
    public ProdutosResponseDto atualizar(Integer id, ProdutosRequestDto produtosRequestDto) {
        ProdutosEntity produtos = produtoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Produto não encontrado"));

        validarCodigoUnico(produtosRequestDto.getCodigoAtual(), id);

        mapper.updateEntity(produtosRequestDto, produtos);
        produtos.setFabricante(buscarFabricante(produtosRequestDto.getId_fabricante()));

        return mapper.toResponse(produtoRepository.save(produtos));
    }

    @Transactional
    public ProdutosResponseDto atualizarParcialmente(Integer id, ProdutosPatchRequestDto dto) {
        ProdutosEntity produto = produtoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Produto não encontrado"));

        if (dto.getCodigoAtual() != null) {
            validarCodigoUnico(dto.getCodigoAtual(), id);
        }

        mapper.patchEntity(dto, produto);

        if (dto.getIdFabricante() != null) {
            produto.setFabricante(buscarFabricante(dto.getIdFabricante()));
        }

        return mapper.toResponse(produtoRepository.save(produto));
    }

    @Transactional
    public void deletar(Integer id) {
        ProdutosEntity produto = produtoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Produto não encontrado"));

        if (!produto.getItemProcesso().isEmpty()) {
            throw new BadRequestException("Não é possível excluir um produto vinculado a itens de processo");
        }

        especificacaoTecnicaRepository.findByProdutos_IdProduto(id).ifPresent(especificacaoTecnicaRepository::delete);
        datasheetRepository.findByProdutos_IdProduto(id).ifPresent(datasheetRepository::delete);
        produtoRepository.delete(produto);
    }

    private FabricanteEntity buscarFabricante(Integer idFabricante) {
        return fabricanteRepository.findById(idFabricante)
                .orElseThrow(() -> new NotFoundException("Fabricante não encontrado"));
    }

    private void validarCodigoUnico(String codigoAtual, Integer idProdutoAtual) {
        produtoRepository.findByCodigoAtual(codigoAtual)
                .filter(existente -> !existente.getIdProduto().equals(idProdutoAtual))
                .ifPresent(existente -> {
                    throw new ConflictException("Codigo do produto já existente");
                });
    }
}
