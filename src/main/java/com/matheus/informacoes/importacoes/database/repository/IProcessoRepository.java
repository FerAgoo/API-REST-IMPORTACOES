package com.matheus.informacoes.importacoes.database.repository;

import com.matheus.informacoes.importacoes.database.model.ProcessoEntity;
import com.matheus.informacoes.importacoes.database.model.ProdutosEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface IProcessoRepository extends JpaRepository<ProcessoEntity, Integer>, JpaSpecificationExecutor<ProdutosEntity> {

    Optional<ProcessoEntity> findByCodigoProcesso(String codigo);
    List<ProcessoEntity> findByFabricante_IdFabricante(@Param("id_fabricante")Integer idFabricante);

}
