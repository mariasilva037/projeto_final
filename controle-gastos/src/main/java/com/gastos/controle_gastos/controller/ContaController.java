package com.gastos.controle_gastos.controller;

import com.gastos.controle_gastos.dto.ContaRequest;
import com.gastos.controle_gastos.dto.ContaResponse;
import com.gastos.controle_gastos.service.ContaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/contas")
@RequiredArgsConstructor
public class ContaController {

    private final ContaService contaService;

    @GetMapping
    public List<ContaResponse> listar() {
        return contaService.listar();
    }

    @PostMapping
    public ResponseEntity<ContaResponse> criar(@Valid @RequestBody ContaRequest dados) {
        return ResponseEntity.status(HttpStatus.CREATED).body(contaService.criar(dados));
    }
}