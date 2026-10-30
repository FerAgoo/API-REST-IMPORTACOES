package com.matheus.informacoes.importacoes.dto.response;

import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DatasheetResponseDto {

    Integer idDatasheet;
    String dsTipoLed;
    String dsManutencao;
    String dsTensaoOperacao;
    String dsFrequencia;
    String dsConsumoMax;
    String dsConsumoMed;
    String dsTemperaturaOperacao;
    String dsIpFrontal;
    String dsIpTraseiro;
    String dsPesoM2;

    Integer idProduto;
    String codigoAtual;

}
