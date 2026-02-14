-- Change bookings.status from Postgres enum 'booking_status' to plain TEXT
ALTER TABLE bookings
ALTER COLUMN status TYPE TEXT
    USING status::text;
