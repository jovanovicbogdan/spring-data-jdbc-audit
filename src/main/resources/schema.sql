DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS users_audit;

CREATE TABLE IF NOT EXISTS users (
    user_id BIGSERIAL PRIMARY KEY,
    email character varying(255) NOT NULL,
    password character varying(255) NOT NULL,
    version INTEGER NULL
);

CREATE TABLE IF NOT EXISTS users_audit (
    user_id BIGINT,
    email character varying(255) NOT NULL,
    password character varying(255) NOT NULL,
    operation character varying(10) NOT NULL,
    version INTEGER NULL,
    created_by BIGINT NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    modified_by BIGINT NOT NULL,
    modified_at TIMESTAMPTZ NOT NULL
);
