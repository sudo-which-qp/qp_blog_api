CREATE EXTENSION IF NOT EXISTS pgcrypto;

CREATE TABLE users (
   id              UUID         PRIMARY KEY,
   email           VARCHAR(255) NOT NULL UNIQUE,
   password_hash   VARCHAR(255) NOT NULL,
   name            VARCHAR(100) NOT NULL,
   role            VARCHAR(20)  NOT NULL DEFAULT 'USER',
   email_verified  BOOLEAN      NOT NULL DEFAULT FALSE,
   created_at      TIMESTAMP    NOT NULL DEFAULT NOW(),
   updated_at      TIMESTAMP    NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_users_created_at ON users (created_at);