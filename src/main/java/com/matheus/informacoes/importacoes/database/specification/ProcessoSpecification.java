package com.matheus.informacoes.importacoes.database.specification;

import com.matheus.informacoes.importacoes.database.model.ProcessoEntity;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;

public class ProcessoSpecification {

    private ProcessoSpecification() {
    }

    public static Specification<ProcessoEntity> comFiltros(
            Integer idFabricante, String modal, String trade) {

        return (root, query, cb) -> {

            // Evita N+1 no fabricante; não faz fetch em queries de count (paginação)
            if (Long.class != query.getResultType() && long.class != query.getResultType()) {
                root.fetch("fabricante", JoinType.LEFT);
            }

            var predicates = cb.conjunction();

            if (idFabricante != null) {
                predicates = cb.and(predicates,
                        cb.equal(root.get("fabricante").get("idFabricante"), idFabricante));
            }

            if (modal != null && !modal.isBlank()) {
                predicates = cb.and(predicates,
                        cb.equal(cb.lower(root.get("modal")), modal.trim().toLowerCase()));
            }

            if (trade != null && !trade.isBlank()) {
                predicates = cb.and(predicates,
                        cb.equal(cb.lower(root.get("trade")), trade.trim().toLowerCase()));
            }

            return predicates;
        };
    }
}
