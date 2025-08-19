CREATE TABLE products (
    id UUID PRIMARY KEY NOT NULL,
    name VARCHAR(100) NOT NULL,
    description TEXT NOT NULL,
    price BIGINTEGER  NOT NULL,
    image_url VARCHAR(255)
);