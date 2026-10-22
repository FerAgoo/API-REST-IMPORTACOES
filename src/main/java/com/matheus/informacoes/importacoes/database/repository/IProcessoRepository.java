package com.matheus.informacoes.importacoes.database.repository;

import com.matheus.informacoes.importacoes.database.model.ProcessoEntity;
import com.matheus.informacoes.importacoes.dto.projection.ProcessoProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface IProcessoRepository extends JpaRepository<ProcessoEntity, Integer> {

    Optional<ProcessoEntity> findByCodigoProcesso(String codigo);

    @Query("""
            SELECT p.idProcesso as idProcesso,
                   p.codigoProcesso as codigoProcesso,
                   p.modal as modal,
                   p.trade as trade,
                   f.nome as nome
            FROM ProcessoEntity p
            JOIN p.fabricante f
            """)
    List<ProcessoProjection> findAllProcessos();

    @Query("""
            SELECT p.idProcesso as idProcesso,
                   p.codigoProcesso as codigoProcesso,
                   p.modal as modal,
                   p.trade as trade,
                   f.nome as nome
            FROM ProcessoEntity p
            JOIN p.fabricante f
            WHERE f.idFabricante = :idFabricante
            """)
    List<ProcessoProjection> findByIdFabricante(@Param("idFabricante") Integer idFabricante);
}
