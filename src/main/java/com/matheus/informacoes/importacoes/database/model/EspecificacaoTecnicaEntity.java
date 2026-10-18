package com.matheus.informacoes.importacoes.database.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "especificacao_tecnica")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder

public class EspecificacaoTecnicaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idEspecificacaoTecnica;

    @Column
    private BigDecimal pixelModulo;

    @Column
    private BigDecimal pixelGabinete;

    @Column
    private BigDecimal tamanhoModulo;

    @Column
    private BigDecimal tamanhoGabinete;

    @Column
    private Integer nits;

    @Column
    private String temperaturaCor;

    @Column
    private String anguloVisao;

    @Column
    private Integer refreshRate;

    @Column
    private Integer grayScale;

    @Column
    private Integer contraste;

    @Column
    private String materialGabinete;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_produto")
    private ProdutosEntity produtos;

}
