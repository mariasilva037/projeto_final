package com.gastos.controle_gastos.exception;

import java.time.LocalDateTime;

public record ErroResposta(int status, String mensagem, LocalDateTime momento) {
}