package com.matheus.informacoes.importacoes.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder

public class DatasheetRequestDto {


    private String dsTipoLed;

    @NotNull
    private String dsManutencao;

    @NotNull
    private String dsTensaoOperacao;

    @NotNull
    private String dsFrequencia;

    @NotNull
    private String dsConsumoMax;

    @NotNull
    private String dsConsumoMed;

    @NotNull
    private String dsTemperaturaOperacao;

    @NotNull
    private String dsIpFrontal;

    @NotNull
    private String dsIpTraseiro;

    @NotNull
    private String dsPesoM2;

    @NotNull
    private Integer idProduto;
}
