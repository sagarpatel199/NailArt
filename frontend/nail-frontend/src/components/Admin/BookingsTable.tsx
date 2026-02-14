import { useState } from 'react';
import {
  useAdminBookings,
  useCancelBookingAdmin,
  useMoveBookingAdmin,
  useAvailability,
  type AdminBooking,
} from '../../api/hooks';
import { getIsoRangeForNext30Days } from '../../utils/dateRange' // we'll create this

export default function BookingsTable() {
  const { data, isLoading, error, refetch } = useAdminBookings();
  const cancelMut = useCancelBookingAdmin();
  const moveMut = useMoveBookingAdmin();

  const [selectedForMove, setSelectedForMove] = useState<AdminBooking | null>(null);
  const [selectedNewSlotId, setSelectedNewSlotId] = useState<number | null>(null);

  const { from, to } = getIsoRangeForNext30Days();
  const { data: openSlots } = useAvailability({ from, to });

  if (isLoading) return <p>Loading bookings...</p>;
  if (error) return <p style={{ color: 'red' }}>Failed to load bookings.</p>;
  if (!data || data.length === 0) return <p>No bookings yet.</p>;

  const formatLocal = (iso: string) =>
    new Date(iso).toLocaleString(undefined, {
      dateStyle: 'medium',
      timeStyle: 'short',
    });

  const handleCancel = async (id: number) => {
    const reason = window.prompt('Reason for cancellation? (optional)');
    await cancelMut.mutateAsync({ id, reason: reason ?? undefined });
    await refetch();
  };

  const handleStartMove = (b: AdminBooking) => {
    setSelectedForMove(b);
    setSelectedNewSlotId(null);
  };

  const handleConfirmMove = async () => {
    if (!selectedForMove || selectedNewSlotId == null) return;
    await moveMut.mutateAsync({
      id: selectedForMove.id,
      newSlotId: selectedNewSlotId,
    });
    setSelectedForMove(null);
    setSelectedNewSlotId(null);
    await refetch();
  };

  return (
    <div style={{ marginTop: '2rem' }}>
      <h2>Bookings</h2>
      <table border={1} cellPadding={6} cellSpacing={0}>
        <thead>
          <tr>
            <th>ID</th>
            <th>Service</th>
            <th>Status</th>
            <th>Start (local)</th>
            <th>End (local)</th>
            <th>Notes</th>
            <th />
          </tr>
        </thead>
        <tbody>
          {data.map((b) => (
            <tr key={b.id}>
              <td>{b.id}</td>
              <td>{b.serviceName}</td>
              <td>{b.status}</td>
              <td>{formatLocal(b.slotStartLocal)}</td>
              <td>{formatLocal(b.slotEndLocal)}</td>
              <td>{b.notes}</td>
              <td>
                <button onClick={() => handleCancel(b.id)}>Cancel</button>{' '}
                <button onClick={() => handleStartMove(b)}>Reschedule</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>

      {selectedForMove && (
        <div style={{ marginTop: '1rem', border: '1px solid #ccc', padding: '0.5rem' }}>
          <h3>Reschedule booking #{selectedForMove.id}</h3>
          <p>
            Current: {formatLocal(selectedForMove.slotStartLocal)} →{' '}
            {formatLocal(selectedForMove.slotEndLocal)}
          </p>
          <label>
            New slot:{' '}
            <select
              value={selectedNewSlotId ?? ''}
              onChange={(e) =>
                setSelectedNewSlotId(
                  e.target.value ? Number(e.target.value) : null
                )
              }
            >
              <option value="">Select an open slot</option>
              {openSlots?.map((s) => (
                <option key={s.id} value={s.id}>
                  {s.startLocal} → {s.endLocal}
                </option>
              ))}
            </select>
          </label>{' '}
          <button onClick={handleConfirmMove} disabled={selectedNewSlotId == null}>
            Save
          </button>{' '}
          <button
            type="button"
            onClick={() => {
              setSelectedForMove(null);
              setSelectedNewSlotId(null);
            }}
          >
            Cancel
          </button>
        </div>
      )}
    </div>
  );
}
