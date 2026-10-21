package com.matheus.informacoes.importacoes.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class ProdutosDto {

    @NotBlank
    private String codigoAtual;

    @NotBlank
    private String nome;

    @NotBlank
    private String tipo;

    @NotBlank
    private String tipo_forma;

    @NotBlank
    private String serie;

    @NotNull
    private BigDecimal largura;

    @NotNull
    private BigDecimal altura;

    @NotNull
    private Integer id_fabricante;
}
