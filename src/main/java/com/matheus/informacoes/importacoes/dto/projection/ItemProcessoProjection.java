package com.matheus.informacoes.importacoes.dto.projection;

import com.matheus.informacoes.importacoes.database.model.EspecificacoesConfiguracaoEntity;
import com.matheus.informacoes.importacoes.database.model.ProcessoEntity;
import com.matheus.informacoes.importacoes.database.model.ProdutosEntity;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import java.math.BigDecimal;
import java.util.Set;

public interface ItemProcessoProjection {

    Integer getIditem();
    Integer getQuantidadeUnidades();
    BigDecimal getQuantidadeM2();
    //Processo
    Integer getIdProcesso();
    String getCodigoProcesso();
    //Produtos
    String getCodigoAtual();
    Integer getIdProduto();
    String getNomeProduto();
    //Config
    Integer getIdEspecificacoesConfiguracao();
    Integer getLote();
}
