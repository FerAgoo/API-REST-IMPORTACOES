package com.matheus.informacoes.importacoes.database.repository;
import com.matheus.informacoes.importacoes.database.model.FabricanteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface IFabricanteRepository extends JpaRepository<FabricanteEntity, Integer> {
    Optional<FabricanteEntity> findByNome(String nome);
    Optional<FabricanteEntity> findByIdFabricante(Integer id);
}