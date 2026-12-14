import { useState } from "react";
import { Link } from "react-router-dom";
import { useAuth } from "../context/AuthContext.jsx";

const TIPO_LABEL = {
  cliente: "Cliente",
  prestador: "Prestador",
  admin: "Administrador",
};

export default function Dashboard() {
  const { user, tornarPrestador } = useAuth();
  const [mensagem, setMensagem] = useState("");
  const [erro, setErro] = useState("");
  const [enviando, setEnviando] = useState(false);

  async function virarPrestador() {
    setErro("");
    setMensagem("");
    setEnviando(true);
    try {
      await tornarPrestador();
      setMensagem("Parabéns! Agora você também pode oferecer serviços.");
    } catch (err) {
      setErro(err.message);
    } finally {
      setEnviando(false);
    }
  }

  return (
    <section>
      <h1>Olá, {user.nome}!</h1>
      <p className="muted">
        {user.email} · {TIPO_LABEL[user.tipo] || user.tipo}
      </p>

      {mensagem && <p className="alert alert-success">{mensagem}</p>}
      {erro && <p className="alert alert-error">{erro}</p>}

      <div className="grid">
        <Link className="card card-link" to="/catalogo">
          <h2>Catálogo de serviços</h2>
          <p>Veja os serviços oferecidos e contrate o que precisar.</p>
        </Link>

        <Link className="card card-link" to="/contratacoes/minhas">
          <h2>Minhas contratações</h2>
          <p>Acompanhe seus pedidos e agendamentos.</p>
        </Link>

        {user.tipo === "prestador" ? (
          <>
            <Link className="card card-link" to="/servicos/novo">
              <h2>Cadastrar serviço</h2>
              <p>Anuncie um novo serviço no catálogo.</p>
            </Link>
            <Link className="card card-link" to="/servicos/meus">
              <h2>Meus serviços</h2>
              <p>Veja os serviços que você oferece.</p>
            </Link>
            <Link className="card card-link" to="/contratacoes/recebidas">
              <h2>Pedidos recebidos</h2>
              <p>Gerencie os pedidos dos seus serviços.</p>
            </Link>
          </>
        ) : user.tipo === "admin" ? (
          <Link className="card card-link" to="/admin">
            <h2>Área do administrador</h2>
            <p>
              Você é administrador do ConectaServ. Gerencie usuários,
              serviços e contratações no painel de administração.
            </p>
          </Link>
        ) : (
          <div className="card">
            <h2>Quero ser prestador</h2>
            <p>Ofereça os seus serviços no ConectaServ e receba pedidos.</p>
            <button
              type="button"
              className="btn btn-primary"
              onClick={virarPrestador}
              disabled={enviando}
            >
              {enviando ? "Atualizando..." : "Tornar-se prestador"}
            </button>
          </div>
        )}
      </div>
    </section>
  );
}
