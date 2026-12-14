import { useState } from "react";
import { Link, Navigate, useNavigate } from "react-router-dom";
import { authApi } from "../api.js";
import { useAuth } from "../context/AuthContext.jsx";

export default function Register() {
  const { user } = useAuth();
  const navigate = useNavigate();
  const [nome, setNome] = useState("");
  const [email, setEmail] = useState("");
  const [senha, setSenha] = useState("");
  const [tipo, setTipo] = useState("cliente");
  const [erro, setErro] = useState("");
  const [enviando, setEnviando] = useState(false);

  if (user) {
    return <Navigate to="/" replace />;
  }

  async function handleSubmit(e) {
    e.preventDefault();
    setErro("");
    setEnviando(true);
    try {
      await authApi.register({
        nome: nome.trim(),
        email: email.trim(),
        senha,
        tipo,
      });
      navigate("/login", {
        state: { mensagem: "Conta criada com sucesso! Faça login." },
      });
    } catch (err) {
      setErro(err.message);
    } finally {
      setEnviando(false);
    }
  }

  return (
    <section className="card card-narrow">
      <h1>Criar conta</h1>
      <p className="muted">
        Cadastre-se para contratar serviços ou oferecer os seus.
      </p>

      {erro && <p className="alert alert-error">{erro}</p>}

      <form onSubmit={handleSubmit} className="form">
        <label>
          Nome
          <input
            type="text"
            value={nome}
            onChange={(e) => setNome(e.target.value)}
            required
            autoComplete="name"
          />
        </label>
        <label>
          E-mail
          <input
            type="email"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
            required
            autoComplete="email"
          />
        </label>
        <label>
          Senha
          <input
            type="password"
            value={senha}
            onChange={(e) => setSenha(e.target.value)}
            required
            minLength={6}
            autoComplete="new-password"
          />
          <small className="hint">Mínimo de 6 caracteres.</small>
        </label>
        <label>
          Quero me cadastrar como
          <select value={tipo} onChange={(e) => setTipo(e.target.value)}>
            <option value="cliente">Cliente — contratar serviços</option>
            <option value="prestador">Prestador — oferecer serviços</option>
          </select>
        </label>
        <button type="submit" className="btn btn-primary" disabled={enviando}>
          {enviando ? "Criando conta..." : "Criar conta"}
        </button>
      </form>

      <p className="muted">
        Já tem conta? <Link to="/login">Entrar</Link>
      </p>
    </section>
  );
}
