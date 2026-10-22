package com.matheus.informacoes.importacoes.database.repository;

import com.matheus.informacoes.importacoes.database.model.ProdutosEntity;
import com.matheus.informacoes.importacoes.dto.projection.FabricanteProjection;
import com.matheus.informacoes.importacoes.dto.projection.ProdutosProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface IProdutoRepository extends JpaRepository<ProdutosEntity, Integer>, JpaSpecificationExecutor<ProdutosEntity> {

    Optional<ProdutosEntity> findByCodigoAtual(String codigoAtual);

    @NativeQuery(value = """
    SELECT
            p.id_produto,
            p.codigo_atual,
            p.nome,
            p.tipo,
            p.tipo_forma,
            p.largura,
            p.altura,
            p.serie,
            f.nome AS nome_fabricante
        FROM produtos p
        JOIN qualidade.fabricante f ON p.id_fabricante = f.id_fabricante
""")
    List<ProdutosProjection> findAllProdutos();

    @Query("""
    SELECT 
        p.idProduto AS idProduto,
        p.codigoAtual AS codigoAtual,
        p.nome AS nome,
        p.tipo AS tipo,
        p.tipoForma AS tipoForma,
        p.serie AS serie,
        p.largura AS largura,
        p.altura AS altura,
        f.nome AS nomeFabricante
    FROM ProdutosEntity p
    JOIN p.fabricante f
    WHERE p.idProduto = :id
    """)
    Optional<ProdutosProjection> findByIdProduto(@Param("id") Integer id);

    @Query("""
    SELECT 
        p.idProduto AS idProduto,
        p.codigoAtual AS codigoAtual,
        p.nome AS nome,
        p.tipo AS tipo,
        p.tipoForma AS tipoForma,
        p.serie AS serie,
        p.largura AS largura,
        p.altura AS altura,
        f.nome AS nomeFabricante
    FROM ProdutosEntity p
    JOIN p.fabricante f
    WHERE f.idFabricante = :idFabricante
    """)
    List<ProdutosProjection> findByIdFabricante(@Param("idFabricante") Integer idFabricante);

    @Query("""
    SELECT 
        p.idProduto AS idProduto,
        p.codigoAtual AS codigoAtual,
        p.nome AS nome,
        p.tipo AS tipo,
        p.tipoForma AS tipoForma,
        p.serie AS serie,
        p.largura AS largura,
        p.altura AS altura,
        f.nome AS nomeFabricante
    FROM ProdutosEntity p
    JOIN p.fabricante f
    WHERE p.tipo = :tipo
    """)
    List<ProdutosProjection> findByTipo(@Param("tipo") String tipo);
}
