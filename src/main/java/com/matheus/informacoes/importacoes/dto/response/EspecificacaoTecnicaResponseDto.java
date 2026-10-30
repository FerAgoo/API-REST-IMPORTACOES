package com.matheus.informacoes.importacoes.dto.response;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EspecificacaoTecnicaResponseDto {

    Integer idEspecificacaoTecnica;
    BigDecimal pixelModulo;
    BigDecimal pixelGabinete;
    String tamanhoModulo;
    String tamanhoGabinete;
    Integer nits;
    String temperaturaCor;
    String anguloVisao;
    Integer refreshRate;
    String grayScale;
    String contraste;
    String materialGabinete;
    Integer idProduto;
    String codigoAtual;
    String nomeProduto;
}
