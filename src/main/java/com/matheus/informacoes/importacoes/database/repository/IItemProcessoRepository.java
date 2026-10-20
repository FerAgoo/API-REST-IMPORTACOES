package com.matheus.informacoes.importacoes.database.repository;

import com.matheus.informacoes.importacoes.database.model.ItemProcessoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IItemProcessoRepository extends JpaRepository<ItemProcessoEntity, Integer> {
}
