// src/pages/Book.tsx
import { useMemo, useState } from 'react';
import { useAvailability, useServices, type Slot } from '../api/hooks';
import CalendarView from '../components/CalendarView';
import BookingForm from '../components/BookingForm';
import { mapSlotsToEvents, type CalendarEvent } from '../utils/calendarMapper';


function getIsoRangeForNext30Days(): { from: string; to: string } {
  const now = new Date();

  // start of today in UTC
  const fromDate = new Date(Date.UTC(
    now.getFullYear(),
    now.getMonth(),
    now.getDate(),
    0, 0, 0, 0
  ));

  // 30 days from now, end of day in UTC
  const toDate = new Date(fromDate);
  toDate.setDate(toDate.getDate() + 30);

  return {
    from: fromDate.toISOString(),
    to: toDate.toISOString(),
  };
}

export default function Book() {
  const [selectedSlot, setSelectedSlot] = useState<Slot | null>(null);

  const { from, to } = useMemo(() => getIsoRangeForNext30Days(), []);
  const { data: slots, isLoading, error, refetch } = useAvailability({ from, to });
  const { data: services } = useServices();

  const events: CalendarEvent[] = useMemo(
    () => (slots ? mapSlotsToEvents(slots) : []),
    [slots]
  );

  const handleSelectEvent = (evt: CalendarEvent) => {
    const slot = slots?.find((s) => s.id === evt.id) || null;
    setSelectedSlot(slot);
  };

  return (
    <div style={{ padding: '1rem' }}>
      <h1>Book an Appointment</h1>

      {isLoading && <p>Loading availability...</p>}
      {error && <p style={{ color: 'red' }}>Failed to load availability.</p>}

      {/* Calendar view of slots */}
      {slots && (
        <CalendarView events={events} onSelect={handleSelectEvent} />
      )}

      {/* Simple list view with explicit "Book" buttons */}
      {slots && slots.length > 0 && (
        <div style={{ marginTop: '1.5rem' }}>
          <h2>Available Slots (next 30 days)</h2>
          <ul>
            {slots.map((slot) => (
              <li key={slot.id} style={{ marginBottom: '0.5rem' }}>
                {slot.startLocal} → {slot.endLocal}{' '}
                <button onClick={() => setSelectedSlot(slot)}>
                  Book this slot
                </button>
              </li>
            ))}
          </ul>
        </div>
      )}

      {!isLoading && slots && slots.length === 0 && (
        <p>No available slots in the next 30 days.</p>
      )}

      {/* Booking form appears once a slot is selected */}
      {selectedSlot && services && (
        <div style={{ marginTop: '1.5rem' }}>
          <h2>Selected slot</h2>
          <p>
            {selectedSlot.startLocal} → {selectedSlot.endLocal}
          </p>
          <BookingForm
            slot={selectedSlot}
            services={services}
            onSuccess={() => {
              setSelectedSlot(null);
              refetch();
            }}
          />
        </div>
      )}
    </div>
  );
}
