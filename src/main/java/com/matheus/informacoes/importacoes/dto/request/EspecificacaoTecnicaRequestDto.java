package com.matheus.informacoes.importacoes.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class EspecificacaoTecnicaRequestDto {


    private BigDecimal pixelModulo;

    private BigDecimal pixelGabinete;

    private String tamanhoModulo;

    private String tamanhoGabinete;

    @NotNull
    private Integer nits;

    private String temperaturaCor;

    private String anguloVisao;

    @NotNull
    private Integer refreshRate;

    private Integer grayScale;

    private Integer contraste;

    private String materialGabinete;

    @NotNull
    private Integer idProduto;

}
