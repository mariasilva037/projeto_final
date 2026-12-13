package com.gastos.controle_gastos.service;

import com.gastos.controle_gastos.dto.ContaRequest;
import com.gastos.controle_gastos.dto.ContaResponse;
import com.gastos.controle_gastos.exception.RecursoNaoEncontradoException;
import com.gastos.controle_gastos.model.Conta;
import com.gastos.controle_gastos.model.Usuario;
import com.gastos.controle_gastos.repository.ContaRepository;
import com.gastos.controle_gastos.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ContaService {

    private final ContaRepository contaRepository;
    private final UsuarioRepository usuarioRepository;

    public List<ContaResponse> listar() {
        return contaRepository.findAll().stream().map(this::paraResponse).toList();
    }

    public ContaResponse criar(ContaRequest dados) {
        Usuario usuario = usuarioRepository.findById(dados.usuarioId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));

        Conta conta = new Conta();
        conta.setNome(dados.nome());
        conta.setSaldo(dados.saldo());
        conta.setUsuario(usuario);
        return paraResponse(contaRepository.save(conta));
    }

    private ContaResponse paraResponse(Conta c) {
        return new ContaResponse(c.getId(), c.getNome(), c.getSaldo());
    }
}