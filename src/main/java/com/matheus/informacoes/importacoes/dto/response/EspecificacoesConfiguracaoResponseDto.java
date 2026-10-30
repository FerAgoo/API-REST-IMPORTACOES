package com.matheus.informacoes.importacoes.dto.response;

import com.matheus.informacoes.importacoes.database.model.ItemProcessoEntity;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class EspecificacoesConfiguracaoResponseDto {

    Integer idEspecificacoesConfiguracao;
    String lote;
    String modeloReceiver;
    String scan;
    String versaoFirmware;
    String versaoNovaLCT;
    String rcfgx;
    Integer idItemProcesso;
}
