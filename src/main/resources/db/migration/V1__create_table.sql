create table client(
    id BIGSERIAL PRIMARY KEY,
    name varchar NOT NULL,
    cpf varchar(11) NOT NULL,
    dateOfBirth DATE NOT NULL,
    address VARCHAR NOT NULL,
    number INTEGER NOT NULL,
    neighborhood VARCHAR NOT NULL,
    active BOOLEAN NOT NULL
);