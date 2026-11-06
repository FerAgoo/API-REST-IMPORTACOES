package com.matheus.informacoes.importacoes.database.repository;

import com.matheus.informacoes.importacoes.database.model.ItemProcessoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface IItemProcessoRepository extends JpaRepository<ItemProcessoEntity, Integer>, JpaSpecificationExecutor<ItemProcessoEntity> {
    List<ItemProcessoEntity> findByProcesso_IdProcesso(Integer idProcesso);
}
