package com.matheus.informacoes.importacoes.database.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "datasheet")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder

public class DatasheetEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idDatasheet;

    @Column
    private String dsTipoLed;

    @Column
    private String dsManutencao;

    @Column
    private String dsTensaoOperacao;

    @Column
    private String dsFrequencia;

    @Column
    private String dsConsumoMax;

    @Column
    private String dsConsumoMed;

    @Column
    private String dsTemperaturaOperacao;

    @Column
    private String dsIpFrontal;

    @Column
    private String dsIpTraseiro;

    @Column
    private String dsPesoM2;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_produto")
    private ProdutosEntity produtos;
}
