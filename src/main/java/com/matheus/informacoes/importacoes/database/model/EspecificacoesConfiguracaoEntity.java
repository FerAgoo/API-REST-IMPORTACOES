package com.matheus.informacoes.importacoes.database.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "especificacoes_configuracao")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder

public class EspecificacoesConfiguracaoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idEspecificacoesConfiguracao;

    @Column(nullable = false)
    private String lote;

    @Column
    private String modeloReceiver;

    @Column
    private String scan;

    @Column
    private String versaoFirmware;

    @Column
    private String versaoNovaLCT;

    @Column
    private String rcfgx;

    @ManyToOne
    @JoinColumn(name = "id_item")
    private ItemProcessoEntity itemProcesso;
}
