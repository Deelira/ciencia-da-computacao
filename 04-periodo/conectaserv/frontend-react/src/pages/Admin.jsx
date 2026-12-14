import { useEffect, useState } from "react";
import { adminApi } from "../api.js";
import { STATUS_LABEL, formatarData, formatarPreco } from "../utils/format.js";

const TIPO_LABEL = {
  cliente: "Cliente",
  prestador: "Prestador",
  admin: "Administrador",
};

const TIPOS = ["cliente", "prestador", "admin"];

const PROXIMOS_STATUS = {
  pendente: ["aceito", "recusado", "cancelado"],
  aceito: ["concluido", "cancelado"],
  recusado: [],
  concluido: [],
  cancelado: [],
};

export default function Admin() {
  const [contagens, setContagens] = useState(null);
  const [usuarios, setUsuarios] = useState([]);
  const [servicos, setServicos] = useState([]);
  const [contratacoes, setContratacoes] = useState([]);
  const [carregando, setCarregando] = useState(true);
  const [erro, setErro] = useState("");
  const [mensagem, setMensagem] = useState("");
  const [tiposSelecionados, setTiposSelecionados] = useState({});
  const [statusSelecionados, setStatusSelecionados] = useState({});

  useEffect(() => {
    Promise.all([
      adminApi.contagens(),
      adminApi.usuarios(),
      adminApi.servicos(),
      adminApi.contratacoes(),
    ])
      .then(([cont, listaUsuarios, listaServicos, listaContratacoes]) => {
        setContagens(cont);
        setUsuarios(listaUsuarios);
        setServicos(listaServicos);
        setContratacoes(listaContratacoes);
      })
      .catch((err) => setErro(err.message))
      .finally(() => setCarregando(false));
  }, []);

  async function recarregarContagens() {
    try {
      setContagens(await adminApi.contagens());
    } catch {
    }
  }

  async function salvarTipo(usuario) {
    const novoTipo = tiposSelecionados[usuario.id];
    if (!novoTipo || novoTipo === usuario.tipo) {
      return;
    }
    setErro("");
    setMensagem("");
    try {
      const atualizado = await adminApi.alterarTipo(usuario.id, novoTipo);
      setUsuarios((lista) =>
        lista.map((item) =>
          item.id === usuario.id ? { ...item, ...atualizado } : item
        )
      );
      setTiposSelecionados((anterior) => {
        const copia = { ...anterior };
        delete copia[usuario.id];
        return copia;
      });
      await recarregarContagens();
      setMensagem(
        `Tipo de ${atualizado.nome} alterado para ${TIPO_LABEL[atualizado.tipo]}.`
      );
    } catch (err) {
      setErro(err.message);
    }
  }

  async function excluirUsuario(usuario) {
    if (
      !window.confirm(
        `Excluir o usuário "${usuario.nome}" (${usuario.email})? Os serviços e as contratações dele também serão apagados.`
      )
    ) {
      return;
    }
    setErro("");
    setMensagem("");
    try {
      await adminApi.excluirUsuario(usuario.id);
      setUsuarios((lista) =>
        lista.filter((item) => item.id !== usuario.id)
      );
      setServicos((lista) =>
        lista.filter((item) => item.prestador_id !== usuario.id)
      );
      setContratacoes((lista) =>
        lista.filter((item) => item.cliente_id !== usuario.id)
      );
      await recarregarContagens();
      setMensagem(`Usuário ${usuario.nome} excluído.`);
    } catch (err) {
      setErro(err.message);
    }
  }

  async function excluirServico(servico) {
    if (
      !window.confirm(
        `Excluir o serviço "${servico.titulo}"? As contratações dele também serão apagadas.`
      )
    ) {
      return;
    }
    setErro("");
    setMensagem("");
    try {
      await adminApi.excluirServico(servico.id);
      setServicos((lista) =>
        lista.filter((item) => item.id !== servico.id)
      );
      setContratacoes((lista) =>
        lista.filter((item) => item.servico_id !== servico.id)
      );
      await recarregarContagens();
      setMensagem(`Serviço ${servico.titulo} excluído.`);
    } catch (err) {
      setErro(err.message);
    }
  }

  async function alterarStatus(contratacao) {
    const novoStatus = statusSelecionados[contratacao.id];
    if (!novoStatus) {
      return;
    }
    setErro("");
    setMensagem("");
    try {
      const atualizada = await adminApi.alterarStatus(
        contratacao.id,
        novoStatus
      );
      setContratacoes((lista) =>
        lista.map((item) =>
          item.id === contratacao.id ? { ...item, ...atualizada } : item
        )
      );
      setStatusSelecionados((anterior) => {
        const copia = { ...anterior };
        delete copia[contratacao.id];
        return copia;
      });
      setMensagem(
        `Contratação #${contratacao.id} agora está ${STATUS_LABEL[atualizada.status] || atualizada.status}.`
      );
    } catch (err) {
      setErro(err.message);
    }
  }

  if (carregando) {
    return <p className="loading">Carregando painel de administração...</p>;
  }

  return (
    <section>
      <h1>Administração</h1>
      <p className="muted">
        Visão geral do ConectaServ: usuários, serviços e contratações.
      </p>

      {erro && <p className="alert alert-error">{erro}</p>}
      {mensagem && <p className="alert alert-success">{mensagem}</p>}

      {contagens && (
        <div className="grid">
          <article className="card">
            <p className="stat-number">{contagens.total_usuarios}</p>
            <p>Usuários cadastrados</p>
          </article>
          <article className="card">
            <p className="stat-number">{contagens.total_servicos}</p>
            <p>Serviços cadastrados</p>
          </article>
          <article className="card">
            <p className="stat-number">{contagens.total_contratacoes}</p>
            <p>Contratações</p>
          </article>
          <article className="card">
            <p className="stat-number">{contagens.total_admins}</p>
            <p>Administradores</p>
          </article>
        </div>
      )}

      <h2>Usuários</h2>
      {usuarios.length === 0 ? (
        <p className="empty">Nenhum usuário cadastrado.</p>
      ) : (
        <div className="list">
          {usuarios.map((usuario) => {
            const tipoPendente = tiposSelecionados[usuario.id];
            const mudou = tipoPendente && tipoPendente !== usuario.tipo;
            return (
              <article className="card" key={usuario.id}>
                <div className="card-head">
                  <h2>{usuario.nome}</h2>
                  <span className="badge">
                    {TIPO_LABEL[usuario.tipo] || usuario.tipo}
                  </span>
                </div>
                <p className="muted">{usuario.email}</p>
                <div className="actions">
                  <label className="hint" htmlFor={`tipo-${usuario.id}`}>
                    Tipo
                  </label>
                  <select
                    id={`tipo-${usuario.id}`}
                    value={tipoPendente ?? usuario.tipo}
                    onChange={(event) =>
                      setTiposSelecionados((anterior) => ({
                        ...anterior,
                        [usuario.id]: event.target.value,
                      }))
                    }
                    aria-label={`Tipo de ${usuario.nome}`}
                  >
                    {TIPOS.map((tipo) => (
                      <option key={tipo} value={tipo}>
                        {TIPO_LABEL[tipo]}
                      </option>
                    ))}
                  </select>
                  <button
                    type="button"
                    className="btn btn-primary"
                    disabled={!mudou}
                    onClick={() => salvarTipo(usuario)}
                  >
                    Salvar tipo
                  </button>
                  <button
                    type="button"
                    className="btn btn-danger"
                    onClick={() => excluirUsuario(usuario)}
                  >
                    Excluir
                  </button>
                </div>
              </article>
            );
          })}
        </div>
      )}

      <h2>Serviços</h2>
      {servicos.length === 0 ? (
        <p className="empty">Nenhum serviço cadastrado.</p>
      ) : (
        <div className="list">
          {servicos.map((servico) => (
            <article className="card" key={servico.id}>
              <div className="card-head">
                <h2>{servico.titulo}</h2>
                <span className="price">{formatarPreco(servico.preco)}</span>
              </div>
              <p>{servico.descricao}</p>
              <p className="muted">
                Prestador: {servico.prestador_nome || "—"}
              </p>
              <div className="actions">
                <button
                  type="button"
                  className="btn btn-danger"
                  onClick={() => excluirServico(servico)}
                >
                  Excluir
                </button>
              </div>
            </article>
          ))}
        </div>
      )}

      <h2>Contratações</h2>
      {contratacoes.length === 0 ? (
        <p className="empty">Nenhuma contratação registrada.</p>
      ) : (
        <div className="list">
          {contratacoes.map((contratacao) => {
            const proximos =
              PROXIMOS_STATUS[contratacao.status] || [];
            return (
              <article className="card" key={contratacao.id}>
                <div className="card-head">
                  <h2>{contratacao.servico_titulo || "Serviço"}</h2>
                  <span className={`badge badge-${contratacao.status}`}>
                    {STATUS_LABEL[contratacao.status] || contratacao.status}
                  </span>
                </div>
                <p className="muted">
                  Cliente: {contratacao.cliente_nome || "—"}
                </p>
                <p>
                  Agendado para {formatarData(contratacao.data_agendada)}{" "}
                  às {contratacao.hora_agendada}
                </p>
                <p className="price">
                  {formatarPreco(contratacao.servico?.preco)}
                </p>
                {proximos.length > 0 && (
                  <div className="actions">
                    <label
                      className="hint"
                      htmlFor={`status-${contratacao.id}`}
                    >
                      Mudar status
                    </label>
                    <select
                      id={`status-${contratacao.id}`}
                      value={statusSelecionados[contratacao.id] || ""}
                      onChange={(event) =>
                        setStatusSelecionados((anterior) => ({
                          ...anterior,
                          [contratacao.id]: event.target.value,
                        }))
                      }
                      aria-label={`Novo status da contratação ${contratacao.id}`}
                    >
                      <option value="" disabled>
                        Escolha...
                      </option>
                      {proximos.map((status) => (
                        <option key={status} value={status}>
                          {STATUS_LABEL[status] || status}
                        </option>
                      ))}
                    </select>
                    <button
                      type="button"
                      className="btn btn-primary"
                      disabled={!statusSelecionados[contratacao.id]}
                      onClick={() => alterarStatus(contratacao)}
                    >
                      Alterar status
                    </button>
                  </div>
                )}
              </article>
            );
          })}
        </div>
      )}
    </section>
  );
}
