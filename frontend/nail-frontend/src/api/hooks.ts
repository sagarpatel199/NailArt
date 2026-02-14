import { useQuery, useMutation, type UseMutationResult } from '@tanstack/react-query';
import api from './client';

export interface Service {
  id: number;
  name: string;
  description?: string;
  durationMinutes: number;
  priceCents: number;
  active: boolean;
}

export interface Slot {
  id: number;
  startLocal: string;
  endLocal: string;
  startUtc: string;
  endUtc: string;
  status: 'OPEN' | 'HELD' | 'BOOKED' | 'BLOCKED';
}

export interface BookingPayload {
  slotId: number;
  serviceId: number;
  notes?: string;
}

export interface AdminBooking {
  id: number;
  serviceName: string;
  status: string;
  slotStartLocal: string;
  slotEndLocal: string;
  notes?: string;
}

export interface AdminService {
  id: number;
  name: string;
  description?: string;
  durationMinutes: number;
  priceCents: number;
  active: boolean;
}

export const useServices = () =>
  useQuery<Service[]>({
    queryKey: ['services'],
    queryFn: async () => (await api.get('/services')).data,
  });

export const useAvailability = (params: {
  from: string;
  to: string;
  serviceId?: number;
}) =>
  useQuery<Slot[]>({
    queryKey: ['availability', params],
    queryFn: async () => (await api.get('/availability', { params })).data,
    enabled: !!params.from && !!params.to,
  });

export const useHoldSlot = (): UseMutationResult<any, unknown, number> =>
  useMutation({
    mutationFn: (slotId: number) => api.post('/booking/hold', { slotId }),
  });

export const useConfirmBooking = () =>
  useMutation({
    mutationFn: (payload: BookingPayload) =>
      api.post('/booking/confirm', payload),
  });

  export const useAdminBookings = () =>
  useQuery<AdminBooking[]>({
    queryKey: ['admin-bookings'],
    queryFn: async () => (await api.get('/admin/bookings')).data,
  });

  export const useAdminServices = () =>
  useQuery<AdminService[]>({
    queryKey: ['admin-services'],
    queryFn: async () => (await api.get('/admin/services')).data,
  });

export const useCreateService = () =>
  useMutation({
    mutationFn: (payload: Omit<AdminService, 'id'>) =>
      api.post('/admin/services', payload),
  });

export const useUpdateService = () =>
  useMutation({
    mutationFn: (args: { id: number; data: Omit<AdminService, 'id'> }) =>
      api.put(`/admin/services/${args.id}`, args.data),
  });

export const useDeleteService = () =>
  useMutation({
    mutationFn: (id: number) => api.delete(`/admin/services/${id}`),
  });

  export const useCancelBookingAdmin = () =>
  useMutation({
    mutationFn: (args: { id: number; reason?: string }) =>
      api.post(`/admin/bookings/${args.id}/cancel`, {
        reason: args.reason ?? '',
      }),
  });

  export const useMoveBookingAdmin = () =>
  useMutation({
    mutationFn: (args: { id: number; newSlotId: number }) =>
      api.post(`/admin/bookings/${args.id}/move`, {
        newSlotId: args.newSlotId,
      }),
  });

