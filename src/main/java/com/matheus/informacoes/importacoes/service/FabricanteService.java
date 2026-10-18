package com.matheus.informacoes.importacoes.service;

import com.matheus.informacoes.importacoes.database.model.FabricanteEntity;
import com.matheus.informacoes.importacoes.database.repository.IFabricanteRepository;
import com.matheus.informacoes.importacoes.dto.FabricanteDto;
import com.matheus.informacoes.importacoes.dto.FabricanteProjection;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FabricanteService {

    private final IFabricanteRepository fabricanteRepository;

    public List<FabricanteProjection> getAllFabricante(){
       return fabricanteRepository.getAllFabricante();
   }

    public void criarFabricante(FabricanteDto fabricanteDto)throws BadRequestException{
        FabricanteEntity fabricante = fabricanteRepository.findByNome(fabricanteDto.getNome())
                .orElse(null);

        if(fabricante != null){
            throw new BadRequestException("Fabricante ja cadastrado");
        }

        fabricanteRepository.save(FabricanteEntity.builder()
                .nome(fabricanteDto.getNome())
                .build());
    }

}
