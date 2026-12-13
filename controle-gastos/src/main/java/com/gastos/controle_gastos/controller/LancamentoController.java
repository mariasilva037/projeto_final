package com.gastos.controle_gastos.controller;

import com.gastos.controle_gastos.dto.LancamentoRequest;
import com.gastos.controle_gastos.dto.LancamentoResponse;
import com.gastos.controle_gastos.service.LancamentoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.YearMonth;
import java.util.List;

@RestController
@RequestMapping("/lancamentos")
@RequiredArgsConstructor
public class LancamentoController {

    private final LancamentoService lancamentoService;

    @GetMapping
    public List<LancamentoResponse> listar(
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM") YearMonth mes,
            @RequestParam(required = false) String status) {
        return lancamentoService.listar(mes, status);
    }

    @GetMapping("/{id}")
    public LancamentoResponse buscar(@PathVariable Long id) {
        return lancamentoService.buscar(id);
    }

    @PostMapping
    public ResponseEntity<LancamentoResponse> criar(@Valid @RequestBody LancamentoRequest dados) {
        return ResponseEntity.status(HttpStatus.CREATED).body(lancamentoService.criar(dados));
    }

    @PatchMapping("/{id}/pagar")
    public LancamentoResponse pagar(@PathVariable Long id) {
        return lancamentoService.pagar(id);
    }
}