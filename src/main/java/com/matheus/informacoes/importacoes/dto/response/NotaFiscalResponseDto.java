package com.matheus.informacoes.importacoes.dto.response;

import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class NotaFiscalResponseDto {
    Integer idNF;
    String Codigo;
    Integer idProcesso;
    String codigoProcesso;
}
