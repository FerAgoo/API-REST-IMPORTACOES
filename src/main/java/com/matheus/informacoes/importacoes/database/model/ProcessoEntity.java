package com.matheus.informacoes.importacoes.database.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "processo")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder

public class ProcessoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idProcesso;

    @Column(nullable = false, unique = true)
    private String codigoProcesso;

    @Column(nullable = false)
    private String modal;

    @Column(nullable = false)
    private String trade;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, columnDefinition = "varchar(20) default 'ABERTO'")
    private StatusProcesso status;

    @Column
    private LocalDate dataEmbarque;

    @Column
    private LocalDate previsaoChegada;

    @Column
    private LocalDate dataChegada;

    @ManyToOne
    @JoinColumn(name = "id_Fabricante")
    private FabricanteEntity fabricante;

    @OneToMany(mappedBy = "processo")
    private Set<ProformaInvoiceEntity> proformaInvoice = new HashSet<>();

    @OneToMany(mappedBy = "processo")
    private Set<NotaFiscalEntity> notaFiscal = new HashSet<>();

    @OneToMany(mappedBy = "processo")
    private Set<ItemProcessoEntity> itemProcesso = new HashSet<>();

    @PrePersist
    void definirStatusInicial() {
        if (status == null) {
            status = StatusProcesso.ABERTO;
        }
    }
}
