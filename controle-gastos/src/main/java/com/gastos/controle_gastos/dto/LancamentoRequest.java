package com.gastos.controle_gastos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDate;

public record LancamentoRequest(
        @NotBlank(message = "A descrição é obrigatória") String descricao,
        @NotNull(message = "O valor é obrigatório")
        @Positive(message = "O valor deve ser maior que zero") BigDecimal valor,
        @NotBlank(message = "O tipo é obrigatório") String tipo,
        @NotNull(message = "A conta é obrigatória") Long contaId,
        @NotNull(message = "A categoria é obrigatória") Long categoriaId,
        LocalDate data) {
}