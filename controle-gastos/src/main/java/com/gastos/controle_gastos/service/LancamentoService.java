package com.gastos.controle_gastos.service;

import com.gastos.controle_gastos.dto.LancamentoRequest;
import com.gastos.controle_gastos.dto.LancamentoResponse;
import com.gastos.controle_gastos.dto.ResumoCategoria;
import com.gastos.controle_gastos.exception.RecursoNaoEncontradoException;
import com.gastos.controle_gastos.exception.RegraNegocioException;
import com.gastos.controle_gastos.model.Categoria;
import com.gastos.controle_gastos.model.Conta;
import com.gastos.controle_gastos.model.Lancamento;
import com.gastos.controle_gastos.repository.CategoriaRepository;
import com.gastos.controle_gastos.repository.ContaRepository;
import com.gastos.controle_gastos.repository.LancamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class LancamentoService {

    private final LancamentoRepository lancamentoRepository;
    private final ContaRepository contaRepository;
    private final CategoriaRepository categoriaRepository;

    public List<LancamentoResponse> listar(YearMonth mes, String status) {
        List<Lancamento> lista;
        if (mes != null && status != null) {
            lista = lancamentoRepository.findByDataBetweenAndStatus(
                    mes.atDay(1), mes.atEndOfMonth(), status);
        } else if (mes != null) {
            lista = lancamentoRepository.findByDataBetween(mes.atDay(1), mes.atEndOfMonth());
        } else if (status != null) {
            lista = lancamentoRepository.findByStatus(status);
        } else {
            lista = lancamentoRepository.findAll();
        }
        return lista.stream().map(this::paraResponse).toList();
    }

    public LancamentoResponse buscar(Long id) {
        return paraResponse(buscarEntidade(id));
    }

    public LancamentoResponse criar(LancamentoRequest dados) {
        if (!dados.tipo().equals("DESPESA") && !dados.tipo().equals("RECEITA")) {
            throw new RegraNegocioException("O tipo deve ser DESPESA ou RECEITA");
        }
        Conta conta = contaRepository.findById(dados.contaId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Conta não encontrada"));
        Categoria categoria = categoriaRepository.findById(dados.categoriaId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada"));

        Lancamento lancamento = new Lancamento();
        lancamento.setDescricao(dados.descricao());
        lancamento.setValor(dados.valor());
        lancamento.setTipo(dados.tipo());
        lancamento.setStatus("PENDENTE");
        lancamento.setData(dados.data() != null ? dados.data() : LocalDate.now());
        lancamento.setConta(conta);
        lancamento.setCategoria(categoria);
        return paraResponse(lancamentoRepository.save(lancamento));
    }

    public LancamentoResponse pagar(Long id) {
        Lancamento lancamento = buscarEntidade(id);

        if (!lancamento.getStatus().equals("PENDENTE")) {
            throw new RegraNegocioException("Este lançamento já foi pago");
        }

        Conta conta = lancamento.getConta();
        if (lancamento.getTipo().equals("DESPESA")) {
            if (conta.getSaldo().compareTo(lancamento.getValor()) < 0) {
                throw new RegraNegocioException("Saldo insuficiente na conta");
            }
            conta.setSaldo(conta.getSaldo().subtract(lancamento.getValor()));
        } else {
            conta.setSaldo(conta.getSaldo().add(lancamento.getValor()));
        }
        lancamento.setStatus("PAGO");
        return paraResponse(lancamento);
    }

    public List<ResumoCategoria> resumo(YearMonth mes) {
        YearMonth alvo = mes != null ? mes : YearMonth.now();
        return lancamentoRepository.resumoPorCategoria(alvo.atDay(1), alvo.atEndOfMonth());
    }

    private Lancamento buscarEntidade(Long id) {
        return lancamentoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Lançamento não encontrado"));
    }

    private LancamentoResponse paraResponse(Lancamento l) {
        return new LancamentoResponse(l.getId(), l.getDescricao(), l.getValor(),
                l.getTipo(), l.getStatus(), l.getData(),
                l.getConta().getNome(), l.getCategoria().getNome());
    }
}