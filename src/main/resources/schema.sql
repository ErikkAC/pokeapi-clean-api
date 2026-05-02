CREATE TABLE IF NOT EXISTS favorite_pokemon (
    pokemon_id INTEGER PRIMARY KEY,
    name VARCHAR(80) NOT NULL,
    sprite_url VARCHAR(255),
    first_type VARCHAR(40),
    created_at TIMESTAMP NOT NULL
);
