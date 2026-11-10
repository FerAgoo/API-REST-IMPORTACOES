package com.matheus.informacoes.importacoes.dto.request;

import com.matheus.informacoes.importacoes.database.model.StatusProcesso;

import java.time.LocalDate;

public record ProcessoFiltro(
        Integer idFabricante,
        String modal,
        String trade,
        StatusProcesso status,
        LocalDate chegadaDe,
        LocalDate chegadaAte) {

    public boolean possuiPeriodoInvertido() {
        return chegadaDe != null && chegadaAte != null && chegadaDe.isAfter(chegadaAte);
    }
}
