package com.matheus.informacoes.importacoes.dto.request;

import com.matheus.informacoes.importacoes.database.model.StatusProcesso;
import lombok.*;

import java.time.LocalDate;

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
    private StatusProcesso status;
    private LocalDate dataEmbarque;
    private LocalDate previsaoChegada;
    private LocalDate dataChegada;
}
