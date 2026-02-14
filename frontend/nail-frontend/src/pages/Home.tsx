// src/pages/Home.tsx
import { Link } from 'react-router-dom';

export default function Home() {
  return (
    <div style={{ padding: '1rem' }}>
      <h1>Nail Palette – Online Booking</h1>
      <p>
        Welcome to your sister&apos;s nail studio! Book your gel polish, acrylic,
        and nail art appointments online.
      </p>
      <p>
        <Link to="/book">Book an appointment</Link> ·{' '}
        <Link to="/services">View services</Link> ·{' '}
        <Link to="/admin">Admin</Link>
      </p>
    </div>
  );
}
