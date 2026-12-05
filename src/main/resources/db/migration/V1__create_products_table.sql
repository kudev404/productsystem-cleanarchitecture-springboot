CREATE TABLE products (
                          id          UUID           PRIMARY KEY,
                          name        VARCHAR(150)   NOT NULL,
                          description VARCHAR(1000),
                          price       NUMERIC(18, 2) NOT NULL CHECK (price > 0),
                          stock       INTEGER        NOT NULL CHECK (stock >= 0),
                          active      BOOLEAN        NOT NULL DEFAULT TRUE
);