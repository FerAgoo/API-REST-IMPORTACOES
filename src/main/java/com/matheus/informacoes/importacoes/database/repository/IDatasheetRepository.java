package com.matheus.informacoes.importacoes.database.repository;

import com.matheus.informacoes.importacoes.database.model.DatasheetEntity;
import com.matheus.informacoes.importacoes.dto.projection.DatasheetProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface IDatasheetRepository extends JpaRepository<DatasheetEntity, Integer> {

    @Query("""
    SELECT 
        d.idDatasheet AS idDatasheet,
        d.dsTipoLed AS dsTipoLed,
        d.dsManutencao AS dsManutencao,
        d.dsTensaoOperacao AS dsTensaoOperacao,
        d.dsFrequencia AS dsFrequencia,
        d.dsConsumoMax AS dsConsumoMax,
        d.dsConsumoMed AS dsConsumoMed,
        d.dsTemperaturaOperacao AS dsTemperaturaOperacao,
        d.dsIpFrontal AS dsIpFrontal,
        d.dsIpTraseiro AS dsIpTraseiro,
        d.dsPesoM2 AS dsPesoM2,
        p.idProduto AS idProduto,
        p.codigoAtual AS codigoAtual,
        p.nome AS nomeProduto
    FROM DatasheetEntity d
    JOIN d.produtos p
    WHERE p.idProduto = :idProduto
    """)
    Optional<DatasheetProjection> findProjectedByProdutos(@Param("idProduto") Integer idProduto);
}
