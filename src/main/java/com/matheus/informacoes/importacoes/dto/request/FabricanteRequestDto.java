package com.matheus.informacoes.importacoes.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder

public class FabricanteRequestDto {

    @NotBlank(message = "O nome do fabricante é obrigatorio")
    private String nome;
}
