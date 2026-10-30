package com.matheus.informacoes.importacoes.database.repository;


import com.matheus.informacoes.importacoes.database.model.ProdutosEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface IProdutoRepository extends JpaRepository<ProdutosEntity, Integer>, JpaSpecificationExecutor<ProdutosEntity> {

    Optional<ProdutosEntity> findByCodigoAtual(String codigoAtual);

    Optional<ProdutosEntity> findByIdProduto(@Param("idProduto") Integer idProduto);

    List<ProdutosEntity> findByFabricante_IdFabricante(@Param("idFabricante") Integer idFabricante);
}

