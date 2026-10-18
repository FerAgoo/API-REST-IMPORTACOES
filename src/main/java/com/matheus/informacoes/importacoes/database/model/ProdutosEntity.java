package com.matheus.informacoes.importacoes.database.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "produtos")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class ProdutosEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idProduto;

    @Column(nullable = false)
    private String codigoAtual;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String tipo;

    @Column
    private String tipo_forma;

    @Column(nullable = false)
    private String serie;

    @Column(nullable = false)
    private BigDecimal largura;

    @Column(nullable = false)
    private BigDecimal altura;

    @ManyToOne
    @JoinColumn(name = "id_fabricante")
    private FabricanteEntity fabricante;




}
