package com.matheus.informacoes.importacoes.database.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "fabricante")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder

public class FabricanteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idFabricante;

    @Column(nullable = false, unique = true)
    private String nome;

    @OneToMany(mappedBy = "fabricante")
    private Set<ProcessoEntity> idProcesso = new HashSet<>();

    @OneToMany(mappedBy = "fabricante")
    private Set<ProdutosEntity> idProdutos = new HashSet<>();
}
