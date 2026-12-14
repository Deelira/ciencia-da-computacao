import { useEffect, useState } from "react";
import { Link, useNavigate, useParams } from "react-router-dom";
import { contratacoesApi, servicosApi } from "../api.js";
import { formatarPreco } from "../utils/format.js";

export default function Agendar() {
  const { servicoId } = useParams();
  const navigate = useNavigate();
  const [servico, setServico] = useState(null);
  const [carregando, setCarregando] = useState(true);
  const [erro, setErro] = useState("");
  const [data, setData] = useState("");
  const [hora, setHora] = useState("");
  const [enviando, setEnviando] = useState(false);

  useEffect(() => {
    servicosApi
      .porId(servicoId)
      .then((encontrado) => {
        setServico(encontrado);
      })
      .catch((err) => setErro(err.message))
      .finally(() => setCarregando(false));
  }, [servicoId]);

  if (carregando) {
    return <p className="loading">Carregando serviço...</p>;
  }

  if (!servico) {
    return (
      <section className="card card-narrow">
        <h1>Serviço não encontrado</h1>
        {erro && <p className="alert alert-error">{erro}</p>}
        <Link to="/catalogo" className="btn btn-primary">
          Voltar ao catálogo
        </Link>
      </section>
    );
  }

  async function handleSubmit(e) {
    e.preventDefault();
    setErro("");
    setEnviando(true);
    try {
      await contratacoesApi.criar({
        servico_id: servico.id,
        data_agendada: data,
        hora_agendada: hora,
      });
      navigate("/contratacoes/minhas");
    } catch (err) {
      setErro(err.message);
    } finally {
      setEnviando(false);
    }
  }

  const hoje = new Date().toISOString().slice(0, 10);

  return (
    <section className="card card-narrow">
      <h1>Agendar contratação</h1>

      <div className="service-summary">
        <h2>{servico.titulo}</h2>
        <p>{servico.descricao}</p>
        <p className="muted">
          Prestador: {servico.prestador_nome || "—"}
        </p>
        <p className="price">{formatarPreco(servico.preco)}</p>
      </div>

      {erro && <p className="alert alert-error">{erro}</p>}

      <form onSubmit={handleSubmit} className="form">
        <label>
          Data
          <input
            type="date"
            value={data}
            onChange={(e) => setData(e.target.value)}
            required
            min={hoje}
          />
        </label>
        <label>
          Hora
          <input
            type="time"
            value={hora}
            onChange={(e) => setHora(e.target.value)}
            required
          />
        </label>
        <button type="submit" className="btn btn-primary" disabled={enviando}>
          {enviando ? "Agendando..." : "Confirmar agendamento"}
        </button>
      </form>

      <p className="muted">
        O pedido começa como pendente e o prestador precisa aceitar.
      </p>
    </section>
  );
}
