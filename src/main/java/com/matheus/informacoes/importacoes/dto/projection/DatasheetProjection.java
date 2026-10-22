package com.matheus.informacoes.importacoes.dto.projection;

import jakarta.persistence.Column;

public interface DatasheetProjection {

    Integer getIdDatasheet();
    String getDsTipoLed();
    String getDsManutencao();
    String getDsTensaoOperacao();
    String getDsFrequencia();
    String getDsConsumoMax();
    String getDsConsumoMed();
    String getDsTemperaturaOperacao();
    String getDsIpFrontal();
    String getDsIpTraseiro();
    String getDsPesoM2();
    Integer getIdProduto();
    String getCodigoAtual();
    String getNomeProduto();
}
