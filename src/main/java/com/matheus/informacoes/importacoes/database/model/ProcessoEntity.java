package com.matheus.informacoes.importacoes.database.model;

import jakarta.persistence.*;
import lombok.*;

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
    private Integer id;

    @Column(nullable = false, unique = true)
    private String codigoProcesso;

    @Column(nullable = false)
    private String modal;

    @Column(nullable = false)
    private String trade;

    @ManyToOne
    @JoinColumn(name = "id_Fabricante")
    private FabricanteEntity fabricante;


}
