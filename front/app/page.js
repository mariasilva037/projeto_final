"use client";

import { useEffect, useState } from "react";

const API = process.env.NEXT_PUBLIC_API_URL || "http://localhost:8080";

function mesAtual() {
  return new Date().toISOString().slice(0, 7);
}

function dinheiro(valor) {
  return Number(valor).toLocaleString("pt-BR", {
    style: "currency",
    currency: "BRL",
  });
}

function formatarData(data) {
  return data.split("-").reverse().join("/");
}

const formVazio = {
  descricao: "",
  valor: "",
  tipo: "DESPESA",
  contaId: "",
  categoriaId: "",
  data: "",
};

export default function Home() {
  const [contas, setContas] = useState([]);
  const [categorias, setCategorias] = useState([]);
  const [lancamentos, setLancamentos] = useState([]);
  const [resumo, setResumo] = useState([]);
  const [mes, setMes] = useState(mesAtual());
  const [status, setStatus] = useState("");
  const [mensagem, setMensagem] = useState(null);
  const [form, setForm] = useState(formVazio);

  async function chamar(caminho, opcoes) {
    const resposta = await fetch(API + caminho, {
      headers: { "Content-Type": "application/json" },
      ...opcoes,
    });
    const dados = await resposta.json().catch(() => null);
    if (!resposta.ok) {
      throw new Error(dados?.mensagem || "Erro ao falar com a API");
    }
    return dados;
  }

  async function carregar() {
    try {
      const filtro = new URLSearchParams();
      if (mes) filtro.set("mes", mes);
      if (status) filtro.set("status", status);

      const [c, cat, l, r] = await Promise.all([
        chamar("/contas"),
        chamar("/categorias"),
        chamar("/lancamentos?" + filtro.toString()),
        chamar("/relatorios/resumo" + (mes ? "?mes=" + mes : "")),
      ]);
      setContas(c);
      setCategorias(cat);
      setLancamentos(l);
      setResumo(r);
    } catch (e) {
      setMensagem({ tipo: "erro", texto: e.message });
    }
  }

  useEffect(() => {
    carregar();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [mes, status]);

  async function pagar(id) {
    try {
      await chamar(`/lancamentos/${id}/pagar`, { method: "PATCH" });
      setMensagem({ tipo: "ok", texto: "Lançamento pago com sucesso!" });
      carregar();
    } catch (e) {
      setMensagem({ tipo: "erro", texto: e.message });
    }
  }

  async function criar(evento) {
    evento.preventDefault();
    try {
      await chamar("/lancamentos", {
        method: "POST",
        body: JSON.stringify({
          descricao: form.descricao,
          valor: Number(form.valor),
          tipo: form.tipo,
          contaId: Number(form.contaId),
          categoriaId: Number(form.categoriaId),
          data: form.data || null,
        }),
      });
      setMensagem({ tipo: "ok", texto: "Lançamento criado!" });
      setForm(formVazio);
      carregar();
    } catch (e) {
      setMensagem({ tipo: "erro", texto: e.message });
    }
  }

  function mudar(campo, valor) {
    setForm({ ...form, [campo]: valor });
  }

  const saldoTotal = contas.reduce((soma, c) => soma + Number(c.saldo), 0);
  const gastoTotal = resumo.reduce((soma, r) => soma + Number(r.total), 0);
  const pendentes = lancamentos.filter((l) => l.status === "PENDENTE").length;

  return (
    <main>
      <h1>Controle de Gastos</h1>
      <p className="sub">Acompanhe suas contas e pague seus lançamentos.</p>

      {mensagem && (
        <div className={"aviso " + mensagem.tipo}>
          {mensagem.texto}
          <button onClick={() => setMensagem(null)}>x</button>
        </div>
      )}

      <section className="cartoes">
        <div className="cartao">
          <span>Saldo total</span>
          <strong>{dinheiro(saldoTotal)}</strong>
        </div>
        <div className="cartao">
          <span>Gasto no mês</span>
          <strong>{dinheiro(gastoTotal)}</strong>
        </div>
        <div className="cartao">
          <span>Pendentes</span>
          <strong>{pendentes}</strong>
        </div>
      </section>

      <section className="bloco">
        <h2>Contas</h2>
        <ul className="lista">
          {contas.map((c) => (
            <li key={c.id}>
              <span>{c.nome}</span>
              <strong>{dinheiro(c.saldo)}</strong>
            </li>
          ))}
        </ul>
      </section>

      <section className="bloco">
        <h2>Gasto por categoria</h2>
        {resumo.length === 0 ? (
          <p className="vazio">Nenhum gasto neste mês.</p>
        ) : (
          <ul className="lista">
            {resumo.map((r) => (
              <li key={r.categoria}>
                <span>{r.categoria}</span>
                <strong>{dinheiro(r.total)}</strong>
              </li>
            ))}
          </ul>
        )}
      </section>

      <section className="bloco">
        <h2>Lançamentos</h2>
        <div className="filtros">
          <label>
            Mês
            <input
              type="month"
              value={mes}
              onChange={(e) => setMes(e.target.value)}
            />
          </label>
          <label>
            Status
            <select value={status} onChange={(e) => setStatus(e.target.value)}>
              <option value="">Todos</option>
              <option value="PENDENTE">Pendente</option>
              <option value="PAGO">Pago</option>
            </select>
          </label>
        </div>

        <div className="rolagem">
          <table>
            <thead>
              <tr>
                <th>Descrição</th>
                <th>Categoria</th>
                <th>Conta</th>
                <th>Valor</th>
                <th>Data</th>
                <th>Status</th>
                <th></th>
              </tr>
            </thead>
            <tbody>
              {lancamentos.length === 0 && (
                <tr>
                  <td colSpan="7" className="vazio">
                    Nenhum lançamento encontrado.
                  </td>
                </tr>
              )}
              {lancamentos.map((l) => (
                <tr key={l.id}>
                  <td>{l.descricao}</td>
                  <td>{l.categoria}</td>
                  <td>{l.conta}</td>
                  <td>{dinheiro(l.valor)}</td>
                  <td>{formatarData(l.data)}</td>
                  <td>
                    <span className={"selo " + l.status.toLowerCase()}>
                      {l.status}
                    </span>
                  </td>
                  <td>
                    {l.status === "PENDENTE" && (
                      <button className="pagar" onClick={() => pagar(l.id)}>
                        Pagar
                      </button>
                    )}
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </section>

      <section className="bloco">
        <h2>Novo lançamento</h2>
        <form onSubmit={criar} className="formulario">
          <label>
            Descrição
            <input
              value={form.descricao}
              onChange={(e) => mudar("descricao", e.target.value)}
              required
            />
          </label>
          <label>
            Valor
            <input
              type="number"
              step="0.01"
              value={form.valor}
              onChange={(e) => mudar("valor", e.target.value)}
              required
            />
          </label>
          <label>
            Tipo
            <select
              value={form.tipo}
              onChange={(e) => mudar("tipo", e.target.value)}
            >
              <option value="DESPESA">Despesa</option>
              <option value="RECEITA">Receita</option>
            </select>
          </label>
          <label>
            Conta
            <select
              value={form.contaId}
              onChange={(e) => mudar("contaId", e.target.value)}
              required
            >
              <option value="">Escolha...</option>
              {contas.map((c) => (
                <option key={c.id} value={c.id}>
                  {c.nome} (#{c.id})
                </option>
              ))}
            </select>
          </label>
          <label>
            Categoria
            <select
              value={form.categoriaId}
              onChange={(e) => mudar("categoriaId", e.target.value)}
              required
            >
              <option value="">Escolha...</option>
              {categorias.map((c) => (
                <option key={c.id} value={c.id}>
                  {c.nome}
                </option>
              ))}
            </select>
          </label>
          <label>
            Data
            <input
              type="date"
              value={form.data}
              onChange={(e) => mudar("data", e.target.value)}
            />
          </label>
          <button type="submit" className="salvar">
            Salvar
          </button>
        </form>
      </section>
    </main>
  );
}