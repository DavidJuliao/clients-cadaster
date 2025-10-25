create table Users(
    id BIGSERIAL PRIMARY KEY,
    username varchar NOT NULL,
    password varchar NOT NULL,
    role varchar NOT NULL
);