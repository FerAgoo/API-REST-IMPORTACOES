package com.matheus.informacoes.importacoes.database.repository;

import com.matheus.informacoes.importacoes.database.model.DatasheetEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IDatasheetRepository extends JpaRepository<DatasheetEntity, Integer> {
}
