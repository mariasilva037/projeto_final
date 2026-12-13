package com.gastos.controle_gastos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;

public record ContaRequest(
        @NotBlank(message = "O nome é obrigatório") String nome,
        @NotNull(message = "O saldo é obrigatório")
        @PositiveOrZero(message = "O saldo não pode ser negativo") BigDecimal saldo,
        @NotNull(message = "O usuário é obrigatório") Long usuarioId) {
}