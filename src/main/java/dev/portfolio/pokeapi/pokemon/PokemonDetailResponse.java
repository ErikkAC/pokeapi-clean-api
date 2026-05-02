package dev.portfolio.pokeapi.pokemon;

import java.util.List;

public record PokemonDetailResponse(
        Integer id,
        String name,
        Integer height,
        Integer weight,
        List<String> types,
        List<PokemonAbilityResponse> abilities,
        List<PokemonStatResponse> stats,
        String spriteUrl,
        String artworkUrl,
        boolean favorite
) {
}
