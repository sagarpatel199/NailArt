// src/components/ServiceCard.tsx
import { type Service } from '../api/hooks';

interface Props {
  service: Service;
}

export default function ServiceCard({ service }: Props) {
  const price = (service.priceCents ?? 0) / 100;
  return (
    <div className="service-card">
      <h3>{service.name}</h3>
      {service.description && <p>{service.description}</p>}
      <p>
        Duration: {service.durationMinutes} min • Price: ₹{price.toFixed(2)}
      </p>
    </div>
  );
}
