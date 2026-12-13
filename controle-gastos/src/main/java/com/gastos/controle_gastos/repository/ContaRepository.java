package com.gastos.controle_gastos.repository;

import com.gastos.controle_gastos.model.Conta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContaRepository extends JpaRepository<Conta, Long> {
}