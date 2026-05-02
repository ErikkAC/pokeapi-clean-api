package dev.portfolio.pokeapi.pokemon;

public record PokemonSummaryResponse(
        Integer id,
        String name,
        boolean favorite
) {
}
