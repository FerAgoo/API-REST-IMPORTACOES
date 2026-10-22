package com.matheus.informacoes.importacoes.database.specification;

import com.matheus.informacoes.importacoes.database.model.ProdutosEntity;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;

public class ProdutoSpecification {

                public static Specification<ProdutosEntity> comFiltros(
                Integer idFabricante, String tipo, String codigoAtual) {

            return (root, query, cb) -> {
                // Evita duplicar o fetch em queries de count (Specification é reusada p/ paginação)
                if (Long.class != query.getResultType() && long.class != query.getResultType()) {
                    root.fetch("fabricante", JoinType.INNER);
                }

                var predicates = cb.conjunction();

                if (idFabricante != null) {
                    predicates = cb.and(predicates,
                            cb.equal(root.get("fabricante").get("idFabricante"), idFabricante));
                }

                if (tipo != null && !tipo.isBlank()) {
                    predicates = cb.and(predicates,
                            cb.equal(cb.lower(root.get("tipo")), tipo.toLowerCase()));
                }

                if (codigoAtual != null && !codigoAtual.isBlank()) {
                    predicates = cb.and(predicates,
                            cb.equal(root.get("codigoAtual"), codigoAtual));
                }

                return predicates;
            };
        }
}