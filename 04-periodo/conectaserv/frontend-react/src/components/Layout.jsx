import { Link, NavLink, Outlet, useNavigate } from "react-router-dom";
import { useAuth } from "../context/AuthContext.jsx";

export default function Layout() {
  const { user, logout } = useAuth();
  const navigate = useNavigate();

  async function sair() {
    await logout();
    navigate("/login");
  }

  return (
    <div className="app">
      <header className="header">
        <Link to="/" className="logo">
          ConectaServ
        </Link>

        <nav className="nav">
          {user ? (
            <>
              <NavLink to="/" end>
                Início
              </NavLink>
              <NavLink to="/catalogo">Catálogo</NavLink>
              {user.tipo === "prestador" && (
                <>
                  <NavLink to="/servicos/meus">Meus serviços</NavLink>
                  <NavLink to="/contratacoes/recebidas">
                    Pedidos recebidos
                  </NavLink>
                </>
              )}
              <NavLink to="/contratacoes/minhas">Minhas contratações</NavLink>
              {user.tipo === "admin" && (
                <NavLink to="/admin">Administração</NavLink>
              )}
            </>
          ) : (
            <>
              <NavLink to="/login">Entrar</NavLink>
              <NavLink to="/register">Criar conta</NavLink>
            </>
          )}
        </nav>

        {user && (
          <div className="user-area">
            <span>
              Olá, {user.nome} ({user.tipo})
            </span>
            <button type="button" className="btn btn-ghost" onClick={sair}>
              Sair
            </button>
          </div>
        )}
      </header>

      <main className="container">
        <Outlet />
      </main>

      <footer className="footer">ConectaServ — marketplace de serviços</footer>
    </div>
  );
}
