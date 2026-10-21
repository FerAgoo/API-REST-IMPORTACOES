package com.matheus.informacoes.importacoes.dto.projection;



import org.springframework.beans.factory.annotation.Value;

import java.math.BigDecimal;

public interface ProdutosProjection {

    Integer getIdProduto();
    String getCodigoAtual();
    String getNome();
    String getTipo();
    String getTipoForma();
    String getSerie();
    BigDecimal getLargura();
    BigDecimal getAltura();

    String getNomeFabricante();
}
