package com.matheus.informacoes.importacoes.service;

import com.matheus.informacoes.importacoes.database.model.FabricanteEntity;
import com.matheus.informacoes.importacoes.database.repository.IFabricanteRepository;
import com.matheus.informacoes.importacoes.database.repository.IProcessoRepository;
import com.matheus.informacoes.importacoes.database.repository.IProdutoRepository;
import com.matheus.informacoes.importacoes.dto.projection.FabricanteProjection;
import com.matheus.informacoes.importacoes.dto.projection.ProcessoProjection;
import com.matheus.informacoes.importacoes.dto.projection.ProdutosProjection;
import com.matheus.informacoes.importacoes.dto.request.FabricanteRequestDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FabricanteService {

    private final IFabricanteRepository fabricanteRepository;
    private final IProdutoRepository produtoRepository;
    private final IProcessoRepository processoRepository;

    public void criarFabricante(FabricanteRequestDto fabricanteRequestDto)throws BadRequestException{
        FabricanteEntity fabricante = fabricanteRepository.findByNome(fabricanteRequestDto.getNome())
                .orElse(null);

        if(fabricante != null){
            throw new BadRequestException("Fabricante ja cadastrado");
        }

        fabricanteRepository.save(FabricanteEntity.builder()
                .nome(fabricanteRequestDto.getNome())
                .build());
    }

    public List<FabricanteProjection> findAllFabricante(){
        return fabricanteRepository.findAllFabricante();
    }

    public FabricanteProjection findByIdFabricante(Integer id) throws NotFoundException {
        return fabricanteRepository.findProjectedByIdFabricante(id)
                .orElseThrow(() -> new NotFoundException("O Id do frabricante informado não existe"));
    }

    public FabricanteProjection atualizar(Integer id, FabricanteRequestDto fabricanteRequestDto) throws NotFoundException {
        FabricanteEntity fabricante = fabricanteRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Fabricante não encontrado"));

        fabricante.setNome(fabricanteRequestDto.getNome());

        FabricanteEntity fabricanteAtualizado = fabricanteRepository.save(fabricante);

        return fabricanteRepository.findProjectedByIdFabricante(fabricanteAtualizado.getIdFabricante())
                .orElseThrow(() -> new NotFoundException("Fabricante não encontrado"));
    }

    public void deletar(Integer id) throws NotFoundException, BadRequestException {
        FabricanteEntity fabricante = fabricanteRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Fabricante não encontrado"));

        if (!fabricante.getProdutos().isEmpty() || !fabricante.getProcesso().isEmpty()) {
            throw new BadRequestException("Não é possível excluir um fabricante com produtos ou processos vinculados");
        }
        fabricanteRepository.delete(fabricante);
    }
    public List<ProdutosProjection> getProdutosByFabricante(Integer idFabricante) throws NotFoundException {
        return produtoRepository.findByIdFabricante(idFabricante);
    }

    public List<ProcessoProjection> getProcessosByFabricante(Integer idFabricante) throws NotFoundException {
        return processoRepository.findByIdFabricante(idFabricante);
    }

}
