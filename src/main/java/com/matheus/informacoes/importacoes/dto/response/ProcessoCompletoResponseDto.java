package com.matheus.informacoes.importacoes.dto.response;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class ProcessoCompletoResponseDto {

    private ProcessoResponseDto processo;
    private List<ItemProcessoResponseDto> item;
    private List<ProformaInvoiceResponseDto> proformaInvoice;
    private List<NotaFiscalResponseDto> notaFiscal;
}
