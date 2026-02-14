// src/pages/Services.tsx
import { useServices } from '../api/hooks';
import ServiceCard from '../components/ServiceCard';

export default function Services() {
  const { data: services, isLoading, error } = useServices();

  if (isLoading) return <p>Loading services...</p>;
  if (error) return <p>Failed to load services.</p>;
  if (!services || services.length === 0)
    return <p>No services configured yet.</p>;

  return (
    <div style={{ padding: '1rem' }}>
      <h1>Services</h1>
      <div className="service-grid">
        {services.map((s) => (
          <ServiceCard key={s.id} service={s} />
        ))}
      </div>
    </div>
  );
}
