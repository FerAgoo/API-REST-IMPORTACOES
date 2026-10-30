package com.matheus.informacoes.importacoes.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class ProformaInvoiceRequestDto {

    @NotBlank
    private String codigo;
    @NotNull
    private Integer Invoice;
    @NotNull
    private Integer idProcesso;
}
