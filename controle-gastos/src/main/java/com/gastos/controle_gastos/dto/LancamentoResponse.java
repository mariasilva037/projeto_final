package com.gastos.controle_gastos.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record LancamentoResponse(
        Long id,
        String descricao,
        BigDecimal valor,
        String tipo,
        String status,
        LocalDate data,
        String conta,
        String categoria) {
}