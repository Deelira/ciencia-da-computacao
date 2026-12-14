import { useEffect, useState } from "react";
import { contratacoesApi } from "../api.js";
import { STATUS_LABEL, formatarData, formatarPreco } from "../utils/format.js";

export default function Recebidas() {
  const [pedidos, setPedidos] = useState([]);
  const [carregando, setCarregando] = useState(true);
  const [erro, setErro] = useState("");

  useEffect(() => {
    contratacoesApi
      .recebidas()
      .then(setPedidos)
      .catch((err) => setErro(err.message))
      .finally(() => setCarregando(false));
  }, []);

  async function mudarStatus(pedido, novoStatus) {
    setErro("");
    try {
      const atualizado = await contratacoesApi.atualizarStatus(
        pedido.id,
        novoStatus
      );
      setPedidos((lista) =>
        lista.map((item) =>
          item.id === pedido.id ? { ...item, ...atualizado } : item
        )
      );
    } catch (err) {
      setErro(err.message);
    }
  }

  if (carregando) {
    return <p className="loading">Carregando pedidos recebidos...</p>;
  }

  return (
    <section>
      <h1>Pedidos recebidos</h1>
      <p className="muted">
        Gerencie os pedidos dos serviços que você oferece.
      </p>

      {erro && <p className="alert alert-error">{erro}</p>}

      {pedidos.length === 0 ? (
        <p className="empty">
          Nenhum pedido recebido ainda. Quando alguém contratar um dos seus
          serviços, o pedido aparece aqui.
        </p>
      ) : (
        <div className="list">
          {pedidos.map((pedido) => (
            <article className="card" key={pedido.id}>
              <div className="card-head">
                <h2>{pedido.servico?.titulo || "Serviço"}</h2>
                <span className={`badge badge-${pedido.status}`}>
                  {STATUS_LABEL[pedido.status] || pedido.status}
                </span>
              </div>
              <p>
                Agendado para {formatarData(pedido.data_agendada)} às{" "}
                {pedido.hora_agendada}
              </p>
              <p className="price">
                {formatarPreco(pedido.servico?.preco)}
              </p>
              <div className="actions">
                {pedido.status === "pendente" && (
                  <>
                    <button
                      type="button"
                      className="btn btn-primary"
                      onClick={() => mudarStatus(pedido, "aceito")}
                    >
                      Aceitar
                    </button>
                    <button
                      type="button"
                      className="btn btn-danger"
                      onClick={() => mudarStatus(pedido, "recusado")}
                    >
                      Recusar
                    </button>
                  </>
                )}
                {pedido.status === "aceito" && (
                  <button
                    type="button"
                    className="btn btn-primary"
                    onClick={() => mudarStatus(pedido, "concluido")}
                  >
                    Concluir
                  </button>
                )}
              </div>
            </article>
          ))}
        </div>
      )}
    </section>
  );
}
