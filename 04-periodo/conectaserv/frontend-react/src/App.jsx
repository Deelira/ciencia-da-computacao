import { Route, Routes } from "react-router-dom";
import Layout from "./components/Layout.jsx";
import ProtectedRoute from "./components/ProtectedRoute.jsx";
import AdminRoute from "./components/AdminRoute.jsx";
import Login from "./pages/Login.jsx";
import Register from "./pages/Register.jsx";
import Dashboard from "./pages/Dashboard.jsx";
import Catalogo from "./pages/Catalogo.jsx";
import ServicoNovo from "./pages/ServicoNovo.jsx";
import MeusServicos from "./pages/MeusServicos.jsx";
import Agendar from "./pages/Agendar.jsx";
import MinhasContratacoes from "./pages/MinhasContratacoes.jsx";
import Recebidas from "./pages/Recebidas.jsx";
import Admin from "./pages/Admin.jsx";

export default function App() {
  return (
    <Routes>
      <Route element={<Layout />}>
        <Route path="/login" element={<Login />} />
        <Route path="/register" element={<Register />} />

        <Route
          path="/"
          element={
            <ProtectedRoute>
              <Dashboard />
            </ProtectedRoute>
          }
        />
        <Route
          path="/catalogo"
          element={
            <ProtectedRoute>
              <Catalogo />
            </ProtectedRoute>
          }
        />
        <Route
          path="/servicos/novo"
          element={
            <ProtectedRoute>
              <ServicoNovo />
            </ProtectedRoute>
          }
        />
        <Route
          path="/servicos/meus"
          element={
            <ProtectedRoute>
              <MeusServicos />
            </ProtectedRoute>
          }
        />
        <Route
          path="/contratacoes/agendar/:servicoId"
          element={
            <ProtectedRoute>
              <Agendar />
            </ProtectedRoute>
          }
        />
        <Route
          path="/contratacoes/minhas"
          element={
            <ProtectedRoute>
              <MinhasContratacoes />
            </ProtectedRoute>
          }
        />
        <Route
          path="/contratacoes/recebidas"
          element={
            <ProtectedRoute>
              <Recebidas />
            </ProtectedRoute>
          }
        />
        <Route
          path="/admin"
          element={
            <AdminRoute>
              <Admin />
            </AdminRoute>
          }
        />

        <Route
          path="*"
          element={<p className="loading">Página não encontrada.</p>}
        />
      </Route>
    </Routes>
  );
}
