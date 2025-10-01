CREATE TABLE IF NOT EXISTS tb_users (
    id VARCHAR(36) PRIMARY KEY,
    email TEXT NOT NULL UNIQUE,
    password_hash TEXT NOT NULL
);

CREATE TABLE tb_process_logs (
     id VARCHAR(36) PRIMARY KEY,
     input_text TEXT NOT NULL,
     output_text TEXT,
     created_at TIMESTAMP NOT NULL,
     result_code INTEGER
);