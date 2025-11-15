import './App.css';
import Dashboard from './modules/Dashboard';
import Form from './modules/Form';
import { Routes, Route, Navigate, useNavigate } from 'react-router-dom';
import axios from 'axios';
import { useEffect, useState, createContext, useContext } from 'react';

// Context lưu trạng thái login toàn app
const AuthContext = createContext();

export const useAuth = () => useContext(AuthContext);

// Provider
const AuthProvider = ({ children }) => {
  const [isLoggedIn, setIsLoggedIn] = useState(false);
  const [isChecking, setIsChecking] = useState(true);

  // Check auth status on mount
  useEffect(() => {
    const checkAuth = async () => {
      try {
        const res = await axios.post(
          'http://localhost:8080/api/v1/user/auth',
          {},
          { withCredentials: true }
        );
        if (res.data.status === 'SUCCESS') {
          setIsLoggedIn(true);
        } else {
          setIsLoggedIn(false);
        }
      } catch (err) {
        setIsLoggedIn(false);
      } finally {
        setIsChecking(false);
      }
    };
    checkAuth();
  }, []);

  const login = async (credentials) => {
    try {
      const res = await axios.post(
        'http://localhost:8080/api/v1/user/login',
        credentials,
        { withCredentials: true }
      );
      if (res.data.status === 'SUCCESS') {
        setIsLoggedIn(true);
        return true;
      }
    } catch (err) { }
    setIsLoggedIn(false);
    return false;
  };

  const logout = async () => {
    try {
      await axios.post('http://localhost:8080/api/v1/user/logout', {}, { withCredentials: true });
    } catch (err) { }
    setIsLoggedIn(false);
  };

  return (
    <AuthContext.Provider value={{ isLoggedIn, isChecking, login, logout }}>
      {children}
    </AuthContext.Provider>
  );
};

// Component bảo vệ route
const ProtectedRoute = ({ children, requireAuth = false }) => {
  const { isLoggedIn, isChecking } = useAuth();

  // Hiển thị loading khi đang check auth
  if (isChecking) {
    return <div className="flex items-center justify-center h-screen">Loading...</div>;
  }

  if (requireAuth && !isLoggedIn) return <Navigate to="/users/login" replace />;
  if (!requireAuth && isLoggedIn) return <Navigate to="/" replace />;

  return children;
};

function App() {
  return (
    <AuthProvider>
      <Routes>
        <Route
          path="/"
          element={
            <ProtectedRoute requireAuth={true}>
              <Dashboard />
            </ProtectedRoute>
          }
        />

        <Route
          path="/users/login"
          element={
            <ProtectedRoute requireAuth={false}>
              <Form isSignInPage={true} />
            </ProtectedRoute>
          }
        />

        <Route
          path="/users/signup"
          element={
            <ProtectedRoute requireAuth={false}>
              <Form isSignInPage={false} />
            </ProtectedRoute>
          }
        />
      </Routes>
    </AuthProvider>
  );
}

export default App;
