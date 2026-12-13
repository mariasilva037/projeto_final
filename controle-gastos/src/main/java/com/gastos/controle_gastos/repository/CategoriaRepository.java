package com.gastos.controle_gastos.repository;

import com.gastos.controle_gastos.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}