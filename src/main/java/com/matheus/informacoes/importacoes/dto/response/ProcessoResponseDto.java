package com.matheus.informacoes.importacoes.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class ProcessoResponseDto {

    Integer idProcesso;
    String codigoProcesso;
    String modal;
    String trade;
    String nomeFabricante;
}
