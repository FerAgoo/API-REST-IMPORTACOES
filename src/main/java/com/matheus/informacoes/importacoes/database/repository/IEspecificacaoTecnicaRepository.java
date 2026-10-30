package com.matheus.informacoes.importacoes.database.repository;

import com.matheus.informacoes.importacoes.database.model.EspecificacaoTecnicaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IEspecificacaoTecnicaRepository extends JpaRepository<EspecificacaoTecnicaEntity, Integer> {
    Optional<EspecificacaoTecnicaEntity> findByProdutos_IdProduto(Integer id);
}
