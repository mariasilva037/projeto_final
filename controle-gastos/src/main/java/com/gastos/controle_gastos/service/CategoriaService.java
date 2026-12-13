package com.gastos.controle_gastos.service;

import com.gastos.controle_gastos.dto.CategoriaRequest;
import com.gastos.controle_gastos.dto.CategoriaResponse;
import com.gastos.controle_gastos.model.Categoria;
import com.gastos.controle_gastos.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public List<CategoriaResponse> listar() {
        return categoriaRepository.findAll().stream()
                .map(c -> new CategoriaResponse(c.getId(), c.getNome()))
                .toList();
    }

    public CategoriaResponse criar(CategoriaRequest dados) {
        Categoria categoria = new Categoria();
        categoria.setNome(dados.nome());
        Categoria salva = categoriaRepository.save(categoria);
        return new CategoriaResponse(salva.getId(), salva.getNome());
    }
}