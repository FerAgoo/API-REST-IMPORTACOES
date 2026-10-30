package com.matheus.informacoes.importacoes.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder

public class ProcessoRequestDto {

    @NotBlank
    private String codigoProcesso;

    @NotBlank
    private String modal;

    @NotBlank
    private String trade;

    @NotNull
    private Integer fabricante;
}
