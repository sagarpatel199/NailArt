// src/components/Admin/AvailabilityManager.tsx
import { useState } from 'react';
import api from '../../api/client';

export default function AvailabilityManager() {
  const [range, setRange] = useState({ from: '', to: '' });
  const [slotMinutes, setSlotMinutes] = useState(30);

  const generate = async () => {
    await api.post('/admin/availability/generate', { ...range, slotMinutes });
    alert('Slots generated');
  };

  const block = async () => {
    await api.post('/admin/blocks', {
      start: range.from,
      end: range.to,
      reason: 'Blocked by admin',
    });
    alert('Blocked!');
  };

  return (
    <div className="space-y-2">
      <h2>Manage Availability</h2>
      <div>
        <label>
          From:{' '}
          <input
            type="datetime-local"
            value={range.from}
            onChange={(e) =>
              setRange((r) => ({ ...r, from: e.target.value }))
            }
          />
        </label>
      </div>
      <div>
        <label>
          To:{' '}
          <input
            type="datetime-local"
            value={range.to}
            onChange={(e) =>
              setRange((r) => ({ ...r, to: e.target.value }))
            }
          />
        </label>
      </div>
      <div>
        <label>
          Slot length (minutes):{' '}
          <input
            type="number"
            value={slotMinutes}
            onChange={(e) => setSlotMinutes(parseInt(e.target.value, 10))}
          />
        </label>
      </div>
      <div className="space-x-2">
        <button onClick={generate}>Generate Slots</button>
        <button onClick={block}>Block Time</button>
      </div>
    </div>
  );
}
