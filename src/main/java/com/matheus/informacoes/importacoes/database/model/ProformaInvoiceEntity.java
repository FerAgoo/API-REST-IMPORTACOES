package com.matheus.informacoes.importacoes.database.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "proforma_invoice")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder

public class ProformaInvoiceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idProforma;

    @Column(nullable = false, unique = true)
    private String codigo;

    @Column(nullable = false)
    private Integer invoice;

    @ManyToOne
    @JoinColumn(name = "id_processo")
    private ProcessoEntity processo;
}
