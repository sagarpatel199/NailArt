import { Routes, Route, Link } from 'react-router-dom';
import Home from './pages/Home';
import Services from './pages/Services';
import Book from './pages/Book';
import AdminDashboard from './pages/AdminDashboard';
import Login from './pages/Login';
import { useAuth } from './context/AuthContext';

export default function App() {
  const { role, logout, username } = useAuth();

  return (
    <div>
      <header style={{ padding: '1rem', borderBottom: '1px solid #ccc' }}>
        <nav style={{ display: 'flex', gap: '1rem', alignItems: 'center' }}>
          <Link to="/">Home</Link>
          <Link to="/services">Services</Link>
          <Link to="/book">Book</Link>
          <Link to="/admin">Admin</Link>
          <span style={{ marginLeft: 'auto' }}>
            {role === 'ADMIN' ? (
              <>
                Signed in as {username}{' '}
                <button onClick={logout}>Logout</button>
              </>
            ) : (
              <Link to="/login">Admin login</Link>
            )}
          </span>
        </nav>
      </header>

      <main>
        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/services" element={<Services />} />
          <Route path="/book" element={<Book />} />
          <Route path="/login" element={<Login />} />
          <Route
            path="/admin"
            element={
              role === 'ADMIN' ? (
                <AdminDashboard />
              ) : (
                <div style={{ padding: '1rem' }}>
                  <h1>Admin only</h1>
                  <p>
                    Please <Link to="/login">log in</Link> as admin to access this page.
                  </p>
                </div>
              )
            }
          />
        </Routes>
      </main>
    </div>
  );
}
