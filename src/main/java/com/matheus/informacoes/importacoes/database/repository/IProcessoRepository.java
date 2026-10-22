package com.matheus.informacoes.importacoes.database.repository;

import com.matheus.informacoes.importacoes.database.model.ProcessoEntity;
import com.matheus.informacoes.importacoes.dto.projection.ProcessoProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface IProcessoRepository extends JpaRepository<ProcessoEntity, Integer> {

    Optional<ProcessoEntity> findByCodigoProcesso(String codigo);

    @Query("""
            SELECT idProcesso as idProcesso,
                   codigoProcesso as codigoProcesso,
                   modal as modal,
                   trade as trade
            FROM ProcessoEntity
            """)
    List<ProcessoProjection> findAllProcessos();
}
