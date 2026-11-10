package com.matheus.informacoes.importacoes.database.specification;

import com.matheus.informacoes.importacoes.database.model.ProcessoEntity;
import com.matheus.informacoes.importacoes.dto.request.ProcessoFiltro;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;

public class ProcessoSpecification {

    private ProcessoSpecification() {
    }

    public static Specification<ProcessoEntity> comFiltros(ProcessoFiltro filtro) {
        return (root, query, cb) -> {

            // Evita N+1 no fabricante; não faz fetch em queries de count (paginação)
            if (Long.class != query.getResultType() && long.class != query.getResultType()) {
                root.fetch("fabricante", JoinType.LEFT);
            }

            var predicates = cb.conjunction();

            if (filtro.idFabricante() != null) {
                predicates = cb.and(predicates,
                        cb.equal(root.get("fabricante").get("idFabricante"), filtro.idFabricante()));
            }

            if (filtro.modal() != null && !filtro.modal().isBlank()) {
                predicates = cb.and(predicates,
                        cb.equal(cb.lower(root.get("modal")), filtro.modal().trim().toLowerCase()));
            }

            if (filtro.trade() != null && !filtro.trade().isBlank()) {
                predicates = cb.and(predicates,
                        cb.equal(cb.lower(root.get("trade")), filtro.trade().trim().toLowerCase()));
            }

            if (filtro.status() != null) {
                predicates = cb.and(predicates,
                        cb.equal(root.get("status"), filtro.status()));
            }

            if (filtro.chegadaDe() != null) {
                predicates = cb.and(predicates,
                        cb.greaterThanOrEqualTo(root.get("dataChegada"), filtro.chegadaDe()));
            }

            if (filtro.chegadaAte() != null) {
                predicates = cb.and(predicates,
                        cb.lessThanOrEqualTo(root.get("dataChegada"), filtro.chegadaAte()));
            }

            return predicates;
        };
    }
}
