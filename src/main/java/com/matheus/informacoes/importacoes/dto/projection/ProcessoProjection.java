package com.matheus.informacoes.importacoes.dto.projection;

import com.matheus.informacoes.importacoes.database.model.FabricanteEntity;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public interface ProcessoProjection {

    Integer getIdProcesso();
    String getCodigoProcesso();
    String getModal();
    String getTrade();
    String getNome();

}
