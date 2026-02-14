-- V4__change_availability_status_to_text.sql

-- 1) Drop the default that still depends on the enum type
ALTER TABLE availability_slots
    ALTER COLUMN status DROP DEFAULT;

-- 2) Change the column type from enum to varchar, casting existing values
ALTER TABLE availability_slots
ALTER COLUMN status TYPE varchar(32) USING status::text;

-- 3) (optional but nice) set a new default value as plain text
ALTER TABLE availability_slots
    ALTER COLUMN status SET DEFAULT 'OPEN';

-- 4) Now it’s safe to drop the old enum type
DROP TYPE IF EXISTS slot_status;
