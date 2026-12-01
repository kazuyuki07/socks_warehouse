CREATE TABLE IF NOT EXISTS warehouse(
    id SERIAL PRIMARY KEY,
    user_id BIGINT
);

CREATE TABLE IF NOT EXISTS warehouse_content(
    id SERIAL PRIMARY KEY,
    socks_id BIGINT NOT NULL,
    warehouse_id BIGINT REFERENCES warehouse(id) NOT NULL,
    quantity INT NOT NULL
);