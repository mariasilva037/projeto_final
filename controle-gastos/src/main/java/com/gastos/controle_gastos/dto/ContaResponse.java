package com.gastos.controle_gastos.dto;

import java.math.BigDecimal;

public record ContaResponse(Long id, String nome, BigDecimal saldo) {
}