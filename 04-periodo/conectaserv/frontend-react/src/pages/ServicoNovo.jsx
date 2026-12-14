import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { servicosApi } from "../api.js";
import { useAuth } from "../context/AuthContext.jsx";

export default function ServicoNovo() {
  const { user } = useAuth();
  const navigate = useNavigate();
  const [titulo, setTitulo] = useState("");
  const [descricao, setDescricao] = useState("");
  const [preco, setPreco] = useState("");
  const [erro, setErro] = useState("");
  const [enviando, setEnviando] = useState(false);

  if (user.tipo !== "prestador") {
    return (
      <section className="card card-narrow">
        <h1>Apenas prestadores</h1>
        <p>
          Só quem é prestador pode cadastrar serviços. Na página inicial você
          pode se tornar prestador.
        </p>
        <Link to="/" className="btn btn-primary">
          Voltar para a página inicial
        </Link>
      </section>
    );
  }

  async function handleSubmit(e) {
    e.preventDefault();
    setErro("");
    setEnviando(true);
    try {
      await servicosApi.criar({
        titulo: titulo.trim(),
        descricao: descricao.trim(),
        preco: Number(preco),
      });
      navigate("/servicos/meus");
    } catch (err) {
      setErro(err.message);
    } finally {
      setEnviando(false);
    }
  }

  return (
    <section className="card card-narrow">
      <h1>Cadastrar serviço</h1>
      <p className="muted">Anuncie um serviço no catálogo do ConectaServ.</p>

      {erro && <p className="alert alert-error">{erro}</p>}

      <form onSubmit={handleSubmit} className="form">
        <label>
          Título
          <input
            type="text"
            value={titulo}
            onChange={(e) => setTitulo(e.target.value)}
            required
            placeholder="Ex.: Limpeza residencial"
          />
        </label>
        <label>
          Descrição
          <textarea
            value={descricao}
            onChange={(e) => setDescricao(e.target.value)}
            required
            rows={4}
            placeholder="Descreva o que o serviço inclui"
          />
        </label>
        <label>
          Preço (R$)
          <input
            type="number"
            value={preco}
            onChange={(e) => setPreco(e.target.value)}
            required
            min="0.01"
            step="0.01"
            placeholder="0,00"
          />
        </label>
        <button type="submit" className="btn btn-primary" disabled={enviando}>
          {enviando ? "Cadastrando..." : "Cadastrar serviço"}
        </button>
      </form>
    </section>
  );
}
