package com.matheus.informacoes.importacoes.dto.request;


import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class NotaFiscalRequestDto {

    @NotBlank
    private String codigo;
}
