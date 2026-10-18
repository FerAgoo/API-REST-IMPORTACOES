package com.matheus.informacoes.importacoes.database.repository;

import com.matheus.informacoes.importacoes.database.model.ProcessoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IProcessoRepository extends JpaRepository<ProcessoEntity, Integer> {

    Optional<ProcessoEntity> findByCodigoProcesso(String codigo);
}
