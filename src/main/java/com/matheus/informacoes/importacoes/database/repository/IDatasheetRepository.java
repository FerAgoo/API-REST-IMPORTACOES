package com.matheus.informacoes.importacoes.database.repository;
import com.matheus.informacoes.importacoes.database.model.DatasheetEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IDatasheetRepository extends JpaRepository<DatasheetEntity, Integer> {

    Optional<DatasheetEntity> findByProdutos_IdProduto(int id);
}
