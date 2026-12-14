import { createContext, useCallback, useContext, useEffect, useState } from "react";
import { authApi } from "../api.js";

const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const [user, setUser] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    authApi
      .me()
      .then(setUser)
      .catch(() => setUser(null))
      .finally(() => setLoading(false));
  }, []);

  const login = useCallback(async (email, senha) => {
    const usuario = await authApi.login({ email, senha });
    setUser(usuario);
    return usuario;
  }, []);

  const logout = useCallback(async () => {
    try {
      await authApi.logout();
    } finally {
      setUser(null);
    }
  }, []);

  const tornarPrestador = useCallback(async () => {
    const usuario = await authApi.tornarPrestador();
    setUser(usuario);
    return usuario;
  }, []);

  return (
    <AuthContext.Provider value={{ user, loading, login, logout, tornarPrestador }}>
      {children}
    </AuthContext.Provider>
  );
}

export function useAuth() {
  return useContext(AuthContext);
}
