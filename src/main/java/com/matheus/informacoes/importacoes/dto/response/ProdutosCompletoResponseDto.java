package com.matheus.informacoes.importacoes.dto.response;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProdutosCompletoResponseDto {
    ProdutosResponseDto produtos;
    EspecificacaoTecnicaResponseDto  especificacaoTecnica;
    DatasheetResponseDto datasheet;
}
