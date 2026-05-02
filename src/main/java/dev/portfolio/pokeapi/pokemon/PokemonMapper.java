package dev.portfolio.pokeapi.pokemon;

import dev.portfolio.pokeapi.external.pokeapi.NamedApiResource;
import dev.portfolio.pokeapi.external.pokeapi.PokemonApiResponse;
import dev.portfolio.pokeapi.favorites.FavoritePokemon;
import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
class PokemonMapper {

    PokemonDetailResponse toDetail(PokemonApiResponse pokemon, boolean favorite) {
        return new PokemonDetailResponse(
                pokemon.id(),
                pokemon.name(),
                pokemon.height(),
                pokemon.weight(),
                pokemon.types().stream()
                        .sorted(Comparator.comparing(PokemonApiResponse.PokemonTypeSlot::slot))
                        .map(slot -> slot.type().name())
                        .toList(),
                pokemon.abilities().stream()
                        .sorted(Comparator.comparing(PokemonApiResponse.PokemonAbilitySlot::slot))
                        .map(slot -> new PokemonAbilityResponse(slot.ability().name(), slot.hidden()))
                        .toList(),
                pokemon.stats().stream()
                        .map(slot -> new PokemonStatResponse(slot.stat().name(), slot.baseStat()))
                        .toList(),
                pokemon.sprites().frontDefault(),
                pokemon.sprites().artworkUrl(),
                favorite
        );
    }

    PokemonSummaryResponse toSummary(NamedApiResource resource, boolean favorite) {
        Integer id = extractId(resource.url());
        return new PokemonSummaryResponse(id, resource.name(), favorite);
    }

    FavoritePokemon toFavorite(PokemonApiResponse pokemon) {
        List<String> types = pokemon.types().stream()
                .sorted(Comparator.comparing(PokemonApiResponse.PokemonTypeSlot::slot))
                .map(slot -> slot.type().name())
                .toList();

        return new FavoritePokemon(
                pokemon.id(),
                pokemon.name(),
                pokemon.sprites().frontDefault(),
                types.isEmpty() ? null : types.get(0),
                Instant.now()
        );
    }

    FavoritePokemonResponse toFavoriteResponse(FavoritePokemon favorite) {
        return new FavoritePokemonResponse(
                favorite.getPokemonId(),
                favorite.getName(),
                favorite.getSpriteUrl(),
                favorite.getFirstType(),
                favorite.getCreatedAt()
        );
    }

    private Integer extractId(String url) {
        if (url == null || url.isBlank()) {
            return null;
        }

        String normalized = url.endsWith("/") ? url.substring(0, url.length() - 1) : url;
        int lastSlash = normalized.lastIndexOf('/');
        return Integer.valueOf(normalized.substring(lastSlash + 1));
    }
}
