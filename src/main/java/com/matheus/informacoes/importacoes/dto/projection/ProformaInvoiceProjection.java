package com.matheus.informacoes.importacoes.dto.projection;

import com.matheus.informacoes.importacoes.database.model.ProcessoEntity;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;


public interface ProformaInvoiceProjection {

   Integer getIdProforma();
   String getCodigo();
   Integer getInvoice();
   Integer getIdProcesso();
   String getCodigoProcesso();
}
