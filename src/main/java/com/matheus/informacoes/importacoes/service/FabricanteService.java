package com.matheus.informacoes.importacoes.service;

import com.matheus.informacoes.importacoes.database.model.FabricanteEntity;
import com.matheus.informacoes.importacoes.database.repository.IFabricanteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FabricanteService {

    private final IFabricanteRepository fabricanteRepository;

    public List<FabricanteEntity> findAllFabricante(){
        return fabricanteRepository.findAll();
    }

}
