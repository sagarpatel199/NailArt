// src/utils/calendarMapper.ts
// src/utils/calendarMapper.ts
import type { Slot } from '../api/hooks';

export interface CalendarEvent {
  id: number;
  title: string;
  start: Date;
  end: Date;
}

export const mapSlotsToEvents = (slots: Slot[]): CalendarEvent[] =>
  slots.map((s) => ({
    id: s.id,
    title: s.status === 'OPEN' ? 'Available' : s.status,
    start: new Date(s.startLocal),
    end: new Date(s.endLocal),
  }));
