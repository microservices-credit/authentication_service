-- Database: authentication

-- DROP DATABASE authentication;

CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    birth_date DATE NOT NULL,
    address VARCHAR(255),
    phone VARCHAR(20),
    email VARCHAR(150) NOT NULL UNIQUE,
    base_salary NUMERIC(15,2) NOT NULL CHECK (base_salary >= 0 AND base_salary <= 15000000)
);

