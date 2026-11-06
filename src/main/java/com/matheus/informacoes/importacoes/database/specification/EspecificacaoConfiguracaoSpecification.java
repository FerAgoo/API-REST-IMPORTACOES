package com.matheus.informacoes.importacoes.database.specification;

import com.matheus.informacoes.importacoes.database.model.EspecificacoesConfiguracaoEntity;
import org.springframework.data.jpa.domain.Specification;

public class EspecificacaoConfiguracaoSpecification {

    public static Specification<EspecificacoesConfiguracaoEntity> comFiltros(Integer idItem, String serie, String lote) {
        return (root, query, criteriaBuilder) -> {

            var predicates = criteriaBuilder.conjunction();

            if (idItem != null) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.equal(root.get("itemProcesso").get("iditem"), idItem));
            }

            if (serie != null && !serie.isBlank()) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.equal(criteriaBuilder.lower(root.get("itemProcesso").get("produtos").get("serie")), serie.toLowerCase()));
            }

            if (lote != null && !lote.isBlank()) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.equal(criteriaBuilder.lower(root.get("lote")), lote.toLowerCase()));
            }

            return predicates;
        };
    }
}
