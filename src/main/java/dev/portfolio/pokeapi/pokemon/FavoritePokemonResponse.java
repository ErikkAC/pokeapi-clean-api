package dev.portfolio.pokeapi.pokemon;

import java.time.Instant;

public record FavoritePokemonResponse(
        Integer id,
        String name,
        String spriteUrl,
        String firstType,
        Instant createdAt
) {
}
