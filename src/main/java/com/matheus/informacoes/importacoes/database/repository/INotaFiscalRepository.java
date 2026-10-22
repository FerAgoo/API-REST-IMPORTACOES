package com.matheus.informacoes.importacoes.database.repository;

import com.matheus.informacoes.importacoes.database.model.NotaFiscalEntity;
import com.matheus.informacoes.importacoes.dto.projection.NotaFiscalProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface INotaFiscalRepository extends JpaRepository<NotaFiscalEntity, Integer> {
        Optional<NotaFiscalEntity> findBycodigo(String codigo);

        @Query("""
        SELECT
        n.idNF as idNF,
        n.codigo as codigo,
        p.idProcesso as idProcesso,
        p.codigoProcesso as codigoProcesso
        FROM NotaFiscalEntity n
        JOIN n.processo p
        WHERE p.idProcesso = :idProcesso
""")
    List<NotaFiscalProjection> findByIdProcesso(Integer idProcesso);
}
