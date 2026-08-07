import React, { createContext, useContext, useState, useEffect } from 'react';
import { User } from '../types';
import api from '../services/api';

interface AuthContextType {
  user: User | null;
  token: string | null;
  isAuthenticated: boolean;
  login: (username: string, password: string) => Promise<boolean>;
  quickLoginAsRole: (role: 'admin' | 'analyst' | 'viewer') => Promise<void>;
  logout: () => void;
  hasRole: (role: string) => boolean;
}

const AuthContext = createContext<AuthContextType | undefined>(undefined);

export const AuthProvider: React.FC<{ children: React.ReactNode }> = ({ children }) => {
  const [user, setUser] = useState<User | null>(() => {
    const savedUser = localStorage.getItem('sentinel_user');
    return savedUser ? JSON.parse(savedUser) : null;
  });
  const [token, setToken] = useState<string | null>(() => {
    return localStorage.getItem('sentinel_token');
  });

  const login = async (username: string, password: string): Promise<boolean> => {
    try {
      const res = await api.post('/auth/login', { username, password });
      const data = res.data;
      const loggedUser: User = {
        id: data.id,
        username: data.username,
        email: data.email,
        fullName: data.fullName,
        department: data.department,
        roles: data.roles || [],
        token: data.token,
      };

      setUser(loggedUser);
      setToken(data.token);
      localStorage.setItem('sentinel_token', data.token);
      localStorage.setItem('sentinel_user', JSON.stringify(loggedUser));
      return true;
    } catch (err) {
      console.error('Login error:', err);
      return false;
    }
  };

  const quickLoginAsRole = async (role: 'admin' | 'analyst' | 'viewer') => {
    const credentials = {
      admin: { username: 'admin', password: 'Password123!' },
      analyst: { username: 'analyst', password: 'Password123!' },
      viewer: { username: 'viewer', password: 'Password123!' },
    };
    const cred = credentials[role];
    await login(cred.username, cred.password);
  };

  const logout = () => {
    setUser(null);
    setToken(null);
    localStorage.removeItem('sentinel_token');
    localStorage.removeItem('sentinel_user');
  };

  const hasRole = (role: string): boolean => {
    if (!user) return false;
    const formatted = role.startsWith('ROLE_') ? role : `ROLE_${role.toUpperCase()}`;
    return user.roles.includes(formatted) || user.roles.includes(role);
  };

  return (
    <AuthContext.Provider
      value={{
        user,
        token,
        isAuthenticated: !!token,
        login,
        quickLoginAsRole,
        logout,
        hasRole,
      }}
    >
      {children}
    </AuthContext.Provider>
  );
};

export const useAuth = () => {
  const context = useContext(AuthContext);
  if (!context) throw new Error('useAuth must be used within an AuthProvider');
  return context;
};
