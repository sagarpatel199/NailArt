-- Drop foreign key constraints that reference the old users table
ALTER TABLE IF EXISTS time_blocks
DROP CONSTRAINT IF EXISTS time_blocks_created_by_fkey;

ALTER TABLE IF EXISTS bookings
DROP CONSTRAINT IF EXISTS bookings_customer_id_fkey;

-- Optionally drop the columns as well, since we no longer use the old User entity
ALTER TABLE IF EXISTS time_blocks
DROP COLUMN IF EXISTS created_by;

ALTER TABLE IF EXISTS bookings
DROP COLUMN IF EXISTS customer_id;

-- Finally, drop the old users table itself
DROP TABLE IF EXISTS users;
