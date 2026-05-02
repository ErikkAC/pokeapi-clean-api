package dev.portfolio.pokeapi.external.pokeapi;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record PokemonApiResponse(
        Integer id,
        String name,
        Integer height,
        Integer weight,
        List<PokemonTypeSlot> types,
        List<PokemonAbilitySlot> abilities,
        List<PokemonStatSlot> stats,
        PokemonSprites sprites
) {

    public record PokemonTypeSlot(
            Integer slot,
            NamedApiResource type
    ) {
    }

    public record PokemonAbilitySlot(
            NamedApiResource ability,
            @JsonProperty("is_hidden") boolean hidden,
            Integer slot
    ) {
    }

    public record PokemonStatSlot(
            @JsonProperty("base_stat") Integer baseStat,
            Integer effort,
            NamedApiResource stat
    ) {
    }

    public record PokemonSprites(
            @JsonProperty("front_default") String frontDefault,
            PokemonSpriteOther other
    ) {
        public String artworkUrl() {
            if (other == null || other.officialArtwork() == null) {
                return null;
            }
            return other.officialArtwork().frontDefault();
        }
    }

    public record PokemonSpriteOther(
            @JsonProperty("official-artwork") PokemonArtwork officialArtwork
    ) {
    }

    public record PokemonArtwork(
            @JsonProperty("front_default") String frontDefault
    ) {
    }
}
