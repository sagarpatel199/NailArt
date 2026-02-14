CREATE TABLE user_accounts (
                               id BIGSERIAL PRIMARY KEY,
                               full_name VARCHAR(255) NOT NULL,
                               username VARCHAR(80) NOT NULL UNIQUE,
                               password_hash VARCHAR(255) NOT NULL,
                               role VARCHAR(20) NOT NULL,
                               phone VARCHAR(50)
);
