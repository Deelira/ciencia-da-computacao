import { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import { contratacoesApi } from "../api.js";
import { STATUS_LABEL, formatarData, formatarPreco } from "../utils/format.js";

export default function MinhasContratacoes() {
  const [contratacoes, setContratacoes] = useState([]);
  const [carregando, setCarregando] = useState(true);
  const [erro, setErro] = useState("");

  useEffect(() => {
    contratacoesApi
      .minhas()
      .then(setContratacoes)
      .catch((err) => setErro(err.message))
      .finally(() => setCarregando(false));
  }, []);

  async function cancelar(contratacao) {
    if (
      !window.confirm(
        `Cancelar a contratação de "${contratacao.servico?.titulo}"?`
      )
    ) {
      return;
    }
    setErro("");
    try {
      const atualizada = await contratacoesApi.atualizarStatus(
        contratacao.id,
        "cancelado"
      );
      setContratacoes((lista) =>
        lista.map((item) =>
          item.id === contratacao.id ? { ...item, ...atualizada } : item
        )
      );
    } catch (err) {
      setErro(err.message);
    }
  }

  if (carregando) {
    return <p className="loading">Carregando suas contratações...</p>;
  }

  return (
    <section>
      <h1>Minhas contratações</h1>
      <p className="muted">Acompanhe os serviços que você contratou.</p>

      {erro && <p className="alert alert-error">{erro}</p>}

      {contratacoes.length === 0 ? (
        <p className="empty">
          Você ainda não contratou nenhum serviço.{" "}
          <Link to="/catalogo">Ver o catálogo</Link>.
        </p>
      ) : (
        <div className="list">
          {contratacoes.map((contratacao) => (
            <article className="card" key={contratacao.id}>
              <div className="card-head">
                <h2>{contratacao.servico?.titulo || "Serviço"}</h2>
                <span className={`badge badge-${contratacao.status}`}>
                  {STATUS_LABEL[contratacao.status] || contratacao.status}
                </span>
              </div>
              <p className="muted">
                Prestador: {contratacao.servico?.prestador_nome || "—"}
              </p>
              <p>
                Agendado para {formatarData(contratacao.data_agendada)} às{" "}
                {contratacao.hora_agendada}
              </p>
              <p className="price">
                {formatarPreco(contratacao.servico?.preco)}
              </p>
              {contratacao.status === "pendente" && (
                <button
                  type="button"
                  className="btn btn-danger"
                  onClick={() => cancelar(contratacao)}
                >
                  Cancelar
                </button>
              )}
            </article>
          ))}
        </div>
      )}
    </section>
  );
}
