package com.matheus.informacoes.importacoes.database.repository;

import com.matheus.informacoes.importacoes.database.model.ItemProcessoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IItemProcessoRepository extends JpaRepository<ItemProcessoEntity, Integer> {
    List<ItemProcessoEntity> findByProcesso_IdProcesso(Integer idProcesso);
}
