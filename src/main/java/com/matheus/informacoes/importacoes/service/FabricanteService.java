package com.matheus.informacoes.importacoes.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.matheus.informacoes.importacoes.database.model.FabricanteEntity;
import com.matheus.informacoes.importacoes.database.model.ProcessoEntity;
import com.matheus.informacoes.importacoes.database.repository.IFabricanteRepository;
import com.matheus.informacoes.importacoes.database.repository.IProcessoRepository;
import com.matheus.informacoes.importacoes.database.repository.IProdutoRepository;
import com.matheus.informacoes.importacoes.dto.request.FabricanteRequestDto;
import com.matheus.informacoes.importacoes.dto.response.FabricanteResponseDto;
import com.matheus.informacoes.importacoes.dto.response.ProcessoResponseDto;
import com.matheus.informacoes.importacoes.dto.response.ProdutosResponseDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.ConflictException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.mapper.FabricanteMapper;
import com.matheus.informacoes.importacoes.mapper.ProcessoMapper;
import com.matheus.informacoes.importacoes.mapper.ProdutosMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FabricanteService {

    private final FabricanteMapper mapper;
    private final ProdutosMapper produtosMapper;
    private final ProcessoMapper processoMapper;
    private final IFabricanteRepository fabricanteRepository;
    private final IProdutoRepository produtoRepository;
    private final IProcessoRepository processoRepository;

    @Transactional
    public FabricanteResponseDto criarFabricante(FabricanteRequestDto fabricanteRequestDto) {
        FabricanteEntity fabricante = fabricanteRepository.findByNome(fabricanteRequestDto.getNome())
                .orElse(null);

        if (fabricante != null) {
            throw new ConflictException("Fabricante ja cadastrado");
        }

        FabricanteEntity entity = mapper.toEntity(fabricanteRequestDto);
        FabricanteEntity savedEntity = fabricanteRepository.save(entity);
        return mapper.toResponse(savedEntity);
    }

    public Page<FabricanteResponseDto> findAllFabricante(Pageable pageable) {
        return fabricanteRepository.findAll(pageable).map(mapper::toResponse);
    }

    public FabricanteResponseDto findByIdFabricante(Integer id) {
        return mapper.toResponse(fabricanteRepository.findByIdFabricante(id)
                .orElseThrow(() -> new NotFoundException("O Id do frabricante informado não existe")));

    }

    @Transactional
    public FabricanteResponseDto atualizar(Integer id, FabricanteRequestDto fabricanteRequestDto){
        FabricanteEntity fabricante = fabricanteRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Fabricante não encontrado"));

        validarNomeUnico(fabricanteRequestDto.getNome(), id);

        mapper.updateEntityFromDto(fabricanteRequestDto, fabricante);

        return mapper.toResponse(fabricanteRepository.save(fabricante));
    }

    private void validarNomeUnico(String nome, Integer idFabricanteAtual) {
        fabricanteRepository.findByNome(nome)
                .filter(existente -> !existente.getIdFabricante().equals(idFabricanteAtual))
                .ifPresent(existente -> {
                    throw new ConflictException("Fabricante ja cadastrado");
                });
    }

    @Transactional
    public void deletar(Integer id){
        FabricanteEntity fabricante = fabricanteRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Fabricante não encontrado"));

        if (!fabricante.getProdutos().isEmpty() || !fabricante.getProcesso().isEmpty()) {
            throw new BadRequestException("Não é possível excluir um fabricante com produtos ou processos vinculados");
        }
        fabricanteRepository.delete(fabricante);
    }

    public List<ProdutosResponseDto> getProdutosByFabricante(Integer idFabricante){
        return produtosMapper.toResponseList(produtoRepository.findByFabricante_IdFabricante(idFabricante));
    }

    public List<ProcessoResponseDto> getProcessosByFabricante(Integer idFabricante){
        List<ProcessoEntity> processosList = processoRepository.findByFabricante_IdFabricante(idFabricante);
        return processoMapper.toResponseList(processosList);
    }

}
