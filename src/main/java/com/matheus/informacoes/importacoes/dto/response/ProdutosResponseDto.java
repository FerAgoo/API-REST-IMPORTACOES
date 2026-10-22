package com.matheus.informacoes.importacoes.dto.response;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class ProdutosResponseDto {

    private Integer idProduto;
    private String codigoAtual;
    private String nome;
    private String tipo;
    private String tipoForma;
    private String serie;
    private BigDecimal largura;
    private BigDecimal altura;
    private String nomeFabricante;
}