package com.matheus.informacoes.importacoes.database.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "item_processo")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder

public class ItemProcessoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer iditem;

    @Column(nullable = false)
    private Integer quantidade_unidades;

    @Column(nullable = false)
    private BigDecimal quantidade_M2;

    @ManyToOne
    @JoinColumn(name = "id_processo")
    private ProcessoEntity processo;

    @ManyToOne
    @JoinColumn(name = "id_produto")
    private ProdutosEntity produtos;

    @OneToMany(mappedBy = "itemProcesso")
    private Set<EspecificacoesConfiguracaoEntity> especificacoesConfiguracao;

}