// src/pages/AdminDashboard.tsx
import AvailabilityManager from '../components/Admin/AvailabilityManager';
import BookingsTable from '../components/Admin/BookingsTable';
import ServiceManager from '../components/Admin/ServiceManager';

export default function AdminDashboard() {
  return (
    <div style={{ padding: '1rem' }}>
      <h1>Admin Dashboard</h1>
      <AvailabilityManager />
      <BookingsTable />
      <ServiceManager />
    </div>
  );
}
