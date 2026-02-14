CREATE TYPE booking_status AS ENUM ('PENDING','CONFIRMED','CANCELLED');
CREATE TYPE slot_status AS ENUM ('OPEN','HELD','BOOKED','BLOCKED');
CREATE TYPE role_name AS ENUM ('ADMIN','CUSTOMER');


CREATE TABLE users (
                       id BIGSERIAL PRIMARY KEY,
                       email VARCHAR(255) UNIQUE NOT NULL,
                       password_hash VARCHAR(255) NOT NULL,
                       full_name VARCHAR(255) NOT NULL,
                       phone VARCHAR(50),
                       role role_name NOT NULL,
                       created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);


CREATE TABLE nail_services (
                               id BIGSERIAL PRIMARY KEY,
                               name VARCHAR(120) NOT NULL,
                               description TEXT,
                               duration_minutes INT NOT NULL,
                               price_cents INT NOT NULL DEFAULT 0,
                               active BOOLEAN NOT NULL DEFAULT TRUE
);


CREATE TABLE business_hours (
                                id BIGSERIAL PRIMARY KEY,
                                day_of_week INT NOT NULL CHECK (day_of_week BETWEEN 1 AND 7), -- 1=Mon
                                start_local TIME NOT NULL,
                                end_local TIME NOT NULL,
                                enabled BOOLEAN NOT NULL DEFAULT TRUE
);


CREATE TABLE time_blocks (
                             id BIGSERIAL PRIMARY KEY,
                             start_utc TIMESTAMPTZ NOT NULL,
                             end_utc TIMESTAMPTZ NOT NULL,
                             reason TEXT,
                             created_by BIGINT REFERENCES users(id)
);


CREATE TABLE availability_slots (
                                    id BIGSERIAL PRIMARY KEY,
                                    start_utc TIMESTAMPTZ NOT NULL,
                                    end_utc TIMESTAMPTZ NOT NULL,
                                    status slot_status NOT NULL DEFAULT 'OPEN',
                                    version INT NOT NULL DEFAULT 0
);
CREATE UNIQUE INDEX ux_slot_unique ON availability_slots(start_utc, end_utc);


CREATE TABLE bookings (
                          id BIGSERIAL PRIMARY KEY,
                          customer_id BIGINT REFERENCES users(id),
                          service_id BIGINT REFERENCES nail_services(id),
                          slot_id BIGINT UNIQUE REFERENCES availability_slots(id),
                          status booking_status NOT NULL DEFAULT 'PENDING',
                          notes TEXT,
                          created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
