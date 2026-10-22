package com.matheus.informacoes.importacoes.database.repository;

import com.matheus.informacoes.importacoes.database.model.ProformaInvoiceEntity;
import com.matheus.informacoes.importacoes.dto.projection.ProformaInvoiceProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface IProformaInvoiceRepository extends JpaRepository<ProformaInvoiceEntity, Integer> {
    Optional<ProformaInvoiceEntity> findByCodigo(String codigo);

    @Query("""
    SELECT
    p.idProforma as idProforma,
    p.codigo as codigo,
    p.invoice as invoice,
    r.idProcesso as idProcesso,
    r.codigoProcesso as codigoProcesso
    FROM ProformaInvoiceEntity p
    JOIN p.processo r
    WHERE r.idProcesso = :idProcesso
""")
    List<ProformaInvoiceProjection>findByIdProcesso(@Param("idProcesso")Integer idProcesso );
}
