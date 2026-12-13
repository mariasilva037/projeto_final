package com.gastos.controle_gastos.controller;

import com.gastos.controle_gastos.dto.ResumoCategoria;
import com.gastos.controle_gastos.service.LancamentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import java.time.YearMonth;
import java.util.List;

@RestController
@RequestMapping("/relatorios")
@RequiredArgsConstructor
public class RelatorioController {

    private final LancamentoService lancamentoService;

    @GetMapping("/resumo")
    public List<ResumoCategoria> resumo(
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM") YearMonth mes) {
        return lancamentoService.resumo(mes);
    }
}