package com.matheus.informacoes.importacoes.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class EspecificacaoConfiguracaoDto {

    @NotNull
    private String Lote;

    @NotNull
    private String modeloReceiver;

    private String scan;

    @NotNull
    private String versaoFirmware;

    @NotNull
    private String versaoNovaLCT;

    @NotNull
    private String rcfgx;

    @NotNull
    private Integer itemProcessoId;
}
