package com.matheus.informacoes.importacoes.database.specification;

import com.matheus.informacoes.importacoes.database.model.ItemProcessoEntity;
import org.springframework.data.jpa.domain.Specification;

public class ItemProcessoSpecification {

    public static Specification<ItemProcessoEntity> comFiltros(Integer idProcesso, Integer idProduto) {
        return (root, query, criteriaBuilder) -> {

            var predicates = criteriaBuilder.conjunction();

            if (idProcesso != null) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.equal(root.get("processo").get("idProcesso"), idProcesso));
            }

            if (idProduto != null) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.equal(root.get("produtos").get("idProduto"), idProduto));
            }

            return predicates;
        };
    }
}
