package com.matheus.informacoes.importacoes.database.repository;

import com.matheus.informacoes.importacoes.database.model.ProformaInvoiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IProformaInvoiceRepository extends JpaRepository<ProformaInvoiceEntity, Integer> {
    Optional<ProformaInvoiceEntity> findByCodigo(String codigo);
}
