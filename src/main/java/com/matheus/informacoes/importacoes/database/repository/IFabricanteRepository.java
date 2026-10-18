package com.matheus.informacoes.importacoes.database.repository;

import com.matheus.informacoes.importacoes.database.model.FabricanteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IFabricanteRepository extends JpaRepository<FabricanteEntity, Integer> {
}
