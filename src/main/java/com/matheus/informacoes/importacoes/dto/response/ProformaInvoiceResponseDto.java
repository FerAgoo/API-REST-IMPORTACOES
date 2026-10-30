package com.matheus.informacoes.importacoes.dto.response;

import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class ProformaInvoiceResponseDto {
    Integer idProforma;
    String codigo;
    Integer invoice;
    Integer idProcesso;
    String codigoProcesso;
}
