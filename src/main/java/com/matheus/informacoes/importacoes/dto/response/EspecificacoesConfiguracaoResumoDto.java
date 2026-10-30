package com.matheus.informacoes.importacoes.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class EspecificacoesConfiguracaoResumoDto {
    private Integer idEspecificacoesConfiguracao;
    private String lote;
}