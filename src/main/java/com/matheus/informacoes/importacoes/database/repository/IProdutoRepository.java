package com.matheus.informacoes.importacoes.database.repository;

import com.matheus.informacoes.importacoes.database.model.ProdutosEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IProdutoRepository extends JpaRepository<ProdutosEntity, Integer> {

    Optional<ProdutosEntity> findByCodigoAtual(String codigoAtual);
}
