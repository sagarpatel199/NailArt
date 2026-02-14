// src/components/BookingForm.tsx
import { useForm } from 'react-hook-form';
import { type Service, type Slot, useConfirmBooking, useHoldSlot } from '../api/hooks';

interface BookingFormProps {
  slot: Slot;
  services: Service[];
  onSuccess?: () => void;
}

interface FormValues {
  serviceId: string;
  notes?: string;
}

export default function BookingForm({ slot, services, onSuccess }: BookingFormProps) {
  const { register, handleSubmit } = useForm<FormValues>();
  const hold = useHoldSlot();
  const confirm = useConfirmBooking();

  const onSubmit = async (data: FormValues) => {
    await hold.mutateAsync(slot.id); // will throw if slot taken
    await confirm.mutateAsync({
      slotId: slot.id,
      serviceId: Number(data.serviceId),
      notes: data.notes,
    });
    onSuccess?.();
    alert('Booking requested!');
  };

  return (
    <form onSubmit={handleSubmit(onSubmit)} className="space-y-3">
      <label>
        Service
        <select {...register('serviceId', { required: true })}>
          <option value="">Select a service</option>
          {services.map((s) => (
            <option key={s.id} value={s.id}>
              {s.name}
            </option>
          ))}
        </select>
      </label>

      <label>
        Notes (design ideas, colors, etc.)
        <textarea {...register('notes')} />
      </label>

      <button type="submit">Book this slot</button>
    </form>
  );
}
