package com.gastos.controle_gastos.repository;

import com.gastos.controle_gastos.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}