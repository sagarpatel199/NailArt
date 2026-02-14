// src/components/CalendarView.tsx
import { Calendar, momentLocalizer } from 'react-big-calendar';
import 'react-big-calendar/lib/css/react-big-calendar.css';
import moment from 'moment';
import type { CalendarEvent } from '../utils/calendarMapper';

const localizer = momentLocalizer(moment);

interface Props {
  events: CalendarEvent[];
  onSelect: (event: CalendarEvent) => void;
}

export default function CalendarView({ events, onSelect }: Props) {
  return (
    <Calendar
      localizer={localizer}
      events={events}
      startAccessor="start"
      endAccessor="end"
      style={{ height: 600 }}
      onSelectEvent={onSelect}
      views={['month', 'week', 'day']}
    />
  );
}
