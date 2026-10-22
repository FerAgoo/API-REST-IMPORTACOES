package com.matheus.informacoes.importacoes.database.repository;

import com.matheus.informacoes.importacoes.database.model.ItemProcessoEntity;
import com.matheus.informacoes.importacoes.dto.projection.ItemProcessoProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IItemProcessoRepository extends JpaRepository<ItemProcessoEntity, Integer> {

    @Query("""
    SELECT 
    i.iditem as iditem,
    i.quantidadeUnidades as quantidadeUnidades,
    i.quantidadeM2 as quantidadeM2,
    p.idProcesso as idProcesso,
    p.codigoProcesso as codigoProcesso,
    d.codigoAtual as codigoAtual,
    d.idProduto as idProduto,
    d.nome as nomeProduto,
    c.idEspecificacoesConfiguracao as idEspecificacoesConfiguracao,
    c.lote as lote
    FROM ItemProcessoEntity i
    JOIN i.processo p
    JOIN i.produtos d
    LEFT JOIN i.especificacoesConfiguracao c
    WHERE p.idProcesso = :idProcesso
""")
    List<ItemProcessoProjection> findByProcesso(@Param("idProcesso")Integer idProcesso);
}
