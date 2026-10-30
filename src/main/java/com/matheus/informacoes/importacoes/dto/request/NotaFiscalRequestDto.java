package com.matheus.informacoes.importacoes.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class NotaFiscalRequestDto {

    @NotBlank
    private String codigo;

    @NotNull
    private Integer idProcesso;
}
