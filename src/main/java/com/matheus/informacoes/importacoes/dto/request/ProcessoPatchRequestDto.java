package com.matheus.informacoes.importacoes.dto.request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class ProcessoPatchRequestDto {

    private String codigoProcesso;
    private String modal;
    private String trade;
    private Integer fabricante;
}
