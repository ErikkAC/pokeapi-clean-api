package dev.portfolio.pokeapi.external.pokeapi;

import java.util.List;

public record PokemonListApiResponse(
        int count,
        String next,
        String previous,
        List<NamedApiResource> results
) {
}
