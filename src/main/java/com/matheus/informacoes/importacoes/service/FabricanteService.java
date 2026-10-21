package com.matheus.informacoes.importacoes.service;

import com.matheus.informacoes.importacoes.database.model.FabricanteEntity;
import com.matheus.informacoes.importacoes.database.repository.IFabricanteRepository;
import com.matheus.informacoes.importacoes.dto.projection.FabricanteProjection;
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

}
