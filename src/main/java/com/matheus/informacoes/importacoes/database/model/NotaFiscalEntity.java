package com.matheus.informacoes.importacoes.database.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "nota_fiscal")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder

public class NotaFiscalEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idNF;

    @Column(nullable = false, unique = true)
    private String codigo;

    @ManyToOne
    @JoinColumn(name = "id_processo")
    private ProcessoEntity processo;
}
