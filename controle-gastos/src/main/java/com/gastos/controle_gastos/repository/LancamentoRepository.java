package com.gastos.controle_gastos.repository;

import com.gastos.controle_gastos.dto.ResumoCategoria;
import com.gastos.controle_gastos.model.Lancamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;

public interface LancamentoRepository extends JpaRepository<Lancamento, Long> {

    List<Lancamento> findByStatus(String status);

    List<Lancamento> findByDataBetween(LocalDate inicio, LocalDate fim);

    List<Lancamento> findByDataBetweenAndStatus(LocalDate inicio, LocalDate fim, String status);

    @Query("SELECT new com.gastos.controle_gastos.dto.ResumoCategoria(l.categoria.nome, SUM(l.valor)) "
            + "FROM Lancamento l "
            + "WHERE l.tipo = 'DESPESA' AND l.data BETWEEN :inicio AND :fim "
            + "GROUP BY l.categoria.nome")
    List<ResumoCategoria> resumoPorCategoria(@Param("inicio") LocalDate inicio,
                                             @Param("fim") LocalDate fim);
}