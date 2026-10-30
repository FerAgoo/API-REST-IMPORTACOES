package com.matheus.informacoes.importacoes.dto.projection;

import java.math.BigDecimal;

public interface EspecificacaoTecnicaProjection {

    Integer getIdEspecificacaoTecnica();
    BigDecimal getPixelModulo();
    BigDecimal getPixelGabinete();
    String getTamanhoModulo();
    String getTamanhoGabinete();
    Integer getNits();
    String getTemperaturaCor();
    String getAnguloVisao();
    Integer getRefreshRate();
    String getGrayScale();
    String getContraste();
    String getMaterialGabinete();

    Integer getIdProduto();
    String getCodigoAtual();
    String getNomeProduto();
}
