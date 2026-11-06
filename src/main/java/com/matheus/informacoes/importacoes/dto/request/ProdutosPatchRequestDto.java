package com.matheus.informacoes.importacoes.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.math.BigDecimal;

/**
 * Atualização parcial de produto: somente os campos informados (não nulos) são alterados.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class ProdutosPatchRequestDto {

    private String codigoAtual;
    private String nome;
    private String tipo;
    private String tipoForma;
    private String serie;
    private BigDecimal largura;
    private BigDecimal altura;

    @JsonProperty("id_fabricante")
    private Integer idFabricante;
}
