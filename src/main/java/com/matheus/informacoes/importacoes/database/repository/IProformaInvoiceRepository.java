package com.matheus.informacoes.importacoes.database.repository;

import com.matheus.informacoes.importacoes.database.model.ProformaInvoiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface IProformaInvoiceRepository extends JpaRepository<ProformaInvoiceEntity, Integer> {
    Optional<ProformaInvoiceEntity> findByCodigo(String codigo);
    List<ProformaInvoiceEntity>findByProcesso_IdProcesso(@Param("idProcesso")Integer idProcesso );
}
