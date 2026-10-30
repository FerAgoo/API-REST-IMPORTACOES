package com.matheus.informacoes.importacoes.database.repository;

import com.matheus.informacoes.importacoes.database.model.NotaFiscalEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface INotaFiscalRepository extends JpaRepository<NotaFiscalEntity, Integer> {
        Optional<NotaFiscalEntity> findBycodigo(String codigo);
        List<NotaFiscalEntity> findByProcesso_IdProcesso(Integer idProcesso);
}
