package com.matheus.informacoes.importacoes.dto.request;

import com.matheus.informacoes.importacoes.database.model.StatusProcesso;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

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

    private StatusProcesso status;

    private LocalDate dataEmbarque;

    private LocalDate previsaoChegada;

    private LocalDate dataChegada;
}
