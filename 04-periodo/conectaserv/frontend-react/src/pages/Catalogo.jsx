import { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { servicosApi } from "../api.js";
import { useAuth } from "../context/AuthContext.jsx";
import { formatarPreco } from "../utils/format.js";

export default function Catalogo() {
  const { user } = useAuth();
  const navigate = useNavigate();
  const [servicos, setServicos] = useState([]);
  const [carregando, setCarregando] = useState(true);
  const [erro, setErro] = useState("");

  useEffect(() => {
    servicosApi
      .catalogo()
      .then(setServicos)
      .catch((err) => setErro(err.message))
      .finally(() => setCarregando(false));
  }, []);

  if (carregando) {
    return <p className="loading">Carregando catálogo...</p>;
  }

  return (
    <section>
      <h1>Catálogo de serviços</h1>
      <p className="muted">
        Encontre o serviço que você precisa e agende a contratação.
      </p>

      {erro && <p className="alert alert-error">{erro}</p>}

      {servicos.length === 0 ? (
        <p className="empty">
          Nenhum serviço disponível no momento. Volte mais tarde!
        </p>
      ) : (
        <div className="grid">
          {servicos.map((servico) => {
            const ehMeu = servico.prestador_id === user.id;
            return (
              <article className="card" key={servico.id}>
                <h2>{servico.titulo}</h2>
                <p>{servico.descricao}</p>
                <p className="muted">
                  Prestador: {servico.prestador_nome || "—"}
                </p>
                <p className="price">{formatarPreco(servico.preco)}</p>
                {ehMeu ? (
                  <button type="button" className="btn" disabled>
                    Seu serviço
                  </button>
                ) : (
                  <button
                    type="button"
                    className="btn btn-primary"
                    onClick={() =>
                      navigate(`/contratacoes/agendar/${servico.id}`)
                    }
                  >
                    Contratar
                  </button>
                )}
              </article>
            );
          })}
        </div>
      )}

      {user.tipo === "prestador" && (
        <p>
          <Link to="/servicos/novo">Cadastrar um novo serviço</Link>
        </p>
      )}
    </section>
  );
}
