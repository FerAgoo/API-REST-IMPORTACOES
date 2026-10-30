package com.matheus.informacoes.importacoes.database.repository;

import com.matheus.informacoes.importacoes.database.model.EspecificacaoTecnicaEntity;
import com.matheus.informacoes.importacoes.database.model.EspecificacoesConfiguracaoEntity;
import com.matheus.informacoes.importacoes.dto.projection.EspecificacaoTecnicaProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface IEspecificacaoTecnicaRepository extends JpaRepository<EspecificacaoTecnicaEntity, Integer> {

    Optional<EspecificacaoTecnicaEntity> findByProdutos_IdProduto(Integer id);
//    @Query("""
//    SELECT
//        e.idEspecificacaoTecnica AS idEspecificacaoTecnica,
//        e.pixelModulo AS pixelModulo,
//        e.pixelGabinete AS pixelGabinete,
//        e.tamanhoModulo AS tamanhoModulo,
//        e.tamanhoGabinete AS tamanhoGabinete,
//        e.nits AS nits,
//        e.temperaturaCor AS temperaturaCor,
//        e.anguloVisao AS anguloVisao,
//        e.refreshRate AS refreshRate,
//        e.grayScale AS grayScale,
//        e.contraste AS contraste,
//        e.materialGabinete AS materialGabinete,
//        p.idProduto AS idProduto,
//        p.codigoAtual AS codigoAtual,
//        p.nome AS nomeProduto
//    FROM EspecificacaoTecnicaEntity e
//    JOIN e.produtos p
//    WHERE p.idProduto = :idProduto
//    """)
//    Optional<EspecificacaoTecnicaProjection> findProjectedByProdutos(@Param("idProduto") Integer idProduto);
}
