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
    String codigo;
    Integer idProcesso;
    String codigoProcesso;
}
