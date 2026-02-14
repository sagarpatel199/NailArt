import { createContext, useContext, useEffect, useState } from 'react';

type Role = 'ADMIN' | null;

interface AuthState {
  token: string | null;
  role: Role;
  username: string | null;
}

interface AuthContextValue extends AuthState {
  login: (data: { token: string; role: string; username: string }) => void;
  logout: () => void;
}

const AuthContext = createContext<AuthContextValue | undefined>(undefined);

const STORAGE_KEY = 'nail_auth';

export function AuthProvider({ children }: { children: React.ReactNode }) {
  const [state, setState] = useState<AuthState>({
    token: null,
    role: null,
    username: null,
  });

  useEffect(() => {
    const raw = localStorage.getItem(STORAGE_KEY);
    if (raw) {
      try {
        const parsed = JSON.parse(raw);
        setState(parsed);
      } catch {}
    }
  }, []);

  const login = (data: { token: string; role: string; username: string }) => {
    const newState: AuthState = {
      token: data.token,
      role: data.role as Role,
      username: data.username,
    };
    setState(newState);
    localStorage.setItem(STORAGE_KEY, JSON.stringify(newState));
    localStorage.setItem('token', data.token); // existing axios interceptor uses this
  };

  const logout = () => {
    setState({ token: null, role: null, username: null });
    localStorage.removeItem(STORAGE_KEY);
    localStorage.removeItem('token');
  };

  return (
    <AuthContext.Provider value={{ ...state, login, logout }}>
      {children}
    </AuthContext.Provider>
  );
}

export function useAuth() {
  const ctx = useContext(AuthContext);
  if (!ctx) throw new Error('useAuth must be used inside AuthProvider');
  return ctx;
}
