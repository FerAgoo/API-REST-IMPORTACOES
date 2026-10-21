package com.matheus.informacoes.importacoes.database.repository;

import com.matheus.informacoes.importacoes.database.model.FabricanteEntity;
import com.matheus.informacoes.importacoes.dto.projection.FabricanteProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;

import java.util.List;
import java.util.Optional;

public interface IFabricanteRepository extends JpaRepository<FabricanteEntity, Integer> {

    Optional<FabricanteEntity> findByNome(String nome);

    @NativeQuery(value = """
    Select id_fabricante,
           nome
    from qualidade.fabricante
""")
    List<FabricanteProjection> findAllFabricante();

    Optional<FabricanteProjection> findProjectedByIdFabricante(Integer id);

}