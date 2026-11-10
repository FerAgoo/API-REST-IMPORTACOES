package com.matheus.informacoes.importacoes.dto.response;

import com.matheus.informacoes.importacoes.database.model.StatusProcesso;
import lombok.*;

import java.time.LocalDate;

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
    StatusProcesso status;
    LocalDate dataEmbarque;
    LocalDate previsaoChegada;
    LocalDate dataChegada;
}
