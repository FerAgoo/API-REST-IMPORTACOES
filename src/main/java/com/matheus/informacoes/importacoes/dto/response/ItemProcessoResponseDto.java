package com.matheus.informacoes.importacoes.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class ItemProcessoResponseDto {
    Integer idItem;
    Integer quantidadeUnidades;
    BigDecimal quantidadeM2;
    Integer idProcesso;
    String codigoProcesso;
    String codigoAtual;
    Integer idProduto;
    String nomeProduto;
    private List<EspecificacoesConfiguracaoResumoDto> especificacoesConfiguracao;

}

