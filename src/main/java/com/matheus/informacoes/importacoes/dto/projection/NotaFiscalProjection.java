package com.matheus.informacoes.importacoes.dto.projection;


import com.matheus.informacoes.importacoes.database.model.ProcessoEntity;

public interface NotaFiscalProjection {

   Integer getidNF();
   String getCodigo();
   Integer getIdProcesso();
   String getCodigoProcesso();
}
