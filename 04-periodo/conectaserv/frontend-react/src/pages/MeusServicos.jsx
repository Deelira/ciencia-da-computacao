import { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import { servicosApi } from "../api.js";
import { formatarPreco } from "../utils/format.js";

export default function MeusServicos() {
  const [servicos, setServicos] = useState([]);
  const [carregando, setCarregando] = useState(true);
  const [erro, setErro] = useState("");
  const [editandoId, setEditandoId] = useState(null);
  const [titulo, setTitulo] = useState("");
  const [descricao, setDescricao] = useState("");
  const [preco, setPreco] = useState("");
  const [salvando, setSalvando] = useState(false);

  useEffect(() => {
    servicosApi
      .meus()
      .then(setServicos)
      .catch((err) => setErro(err.message))
      .finally(() => setCarregando(false));
  }, []);

  function abrirEdicao(servico) {
    setErro("");
    setEditandoId(servico.id);
    setTitulo(servico.titulo);
    setDescricao(servico.descricao);
    setPreco(String(servico.preco));
  }

  async function salvarEdicao(e) {
    e.preventDefault();
    setErro("");
    setSalvando(true);
    try {
      const atualizado = await servicosApi.atualizar(editandoId, {
        titulo: titulo.trim(),
        descricao: descricao.trim(),
        preco: Number(preco),
      });
      setServicos((lista) =>
        lista.map((item) =>
          item.id === editandoId ? { ...item, ...atualizado } : item
        )
      );
      setEditandoId(null);
    } catch (err) {
      setErro(err.message);
    } finally {
      setSalvando(false);
    }
  }

  async function excluirServico(servico) {
    if (!window.confirm(`Excluir o serviço "${servico.titulo}"?`)) {
      return;
    }
    setErro("");
    try {
      await servicosApi.excluir(servico.id);
      setServicos((lista) => lista.filter((item) => item.id !== servico.id));
      if (editandoId === servico.id) {
        setEditandoId(null);
      }
    } catch (err) {
      setErro(err.message);
    }
  }

  if (carregando) {
    return <p className="loading">Carregando seus serviços...</p>;
  }

  return (
    <section>
      <h1>Meus serviços</h1>
      <p className="muted">Os serviços que você oferece no ConectaServ.</p>

      {erro && <p className="alert alert-error">{erro}</p>}

      {servicos.length === 0 ? (
        <p className="empty">
          Você ainda não cadastrou nenhum serviço.{" "}
          <Link to="/servicos/novo">Cadastre o primeiro</Link>.
        </p>
      ) : (
        <div className="grid">
          {servicos.map((servico) => (
            <article className="card" key={servico.id}>
              {editandoId === servico.id ? (
                <form onSubmit={salvarEdicao} className="form">
                  <label>
                    Título
                    <input
                      type="text"
                      value={titulo}
                      onChange={(e) => setTitulo(e.target.value)}
                      required
                    />
                  </label>
                  <label>
                    Descrição
                    <textarea
                      value={descricao}
                      onChange={(e) => setDescricao(e.target.value)}
                      required
                      rows={4}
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
                    />
                  </label>
                  <div className="actions">
                    <button
                      type="submit"
                      className="btn btn-primary"
                      disabled={salvando}
                    >
                      {salvando ? "Salvando..." : "Salvar"}
                    </button>
                    <button
                      type="button"
                      className="btn"
                      onClick={() => setEditandoId(null)}
                    >
                      Cancelar
                    </button>
                  </div>
                </form>
              ) : (
                <>
                  <h2>{servico.titulo}</h2>
                  <p>{servico.descricao}</p>
                  <p className="price">{formatarPreco(servico.preco)}</p>
                  <div className="actions">
                    <button
                      type="button"
                      className="btn btn-ghost"
                      onClick={() => abrirEdicao(servico)}
                    >
                      Editar
                    </button>
                    <button
                      type="button"
                      className="btn btn-danger btn-ghost"
                      onClick={() => excluirServico(servico)}
                    >
                      Excluir
                    </button>
                  </div>
                </>
              )}
            </article>
          ))}
        </div>
      )}

      <p>
        <Link to="/servicos/novo" className="btn btn-primary">
          Cadastrar novo serviço
        </Link>
      </p>
    </section>
  );
}
