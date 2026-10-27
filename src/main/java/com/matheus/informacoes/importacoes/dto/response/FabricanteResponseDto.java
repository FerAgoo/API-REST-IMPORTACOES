package com.matheus.informacoes.importacoes.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder

public class FabricanteResponseDto {

    private Integer idFabricante;
    private String nome;
}
