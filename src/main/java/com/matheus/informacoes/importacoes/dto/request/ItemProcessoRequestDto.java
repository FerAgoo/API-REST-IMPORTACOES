package com.matheus.informacoes.importacoes.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class ItemProcessoRequestDto {

    @NotNull
    private Integer quantidadeUnidades;

    @NotNull
    private BigDecimal quantidadeM2;

    @NotNull
    private Integer idProcesso;

    @NotNull
    private Integer idProduto;
}
