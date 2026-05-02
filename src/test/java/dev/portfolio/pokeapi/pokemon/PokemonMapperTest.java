package dev.portfolio.pokeapi.pokemon;

import static org.assertj.core.api.Assertions.assertThat;

import dev.portfolio.pokeapi.external.pokeapi.NamedApiResource;
import dev.portfolio.pokeapi.external.pokeapi.PokemonApiResponse;
import java.util.List;
import org.junit.jupiter.api.Test;

class PokemonMapperTest {

    private final PokemonMapper mapper = new PokemonMapper();

    @Test
    void mapsPokemonDetailKeepingTypeAndAbilityOrder() {
        PokemonApiResponse pokemon = new PokemonApiResponse(
                25,
                "pikachu",
                4,
                60,
                List.of(new PokemonApiResponse.PokemonTypeSlot(1, new NamedApiResource("electric", null))),
                List.of(new PokemonApiResponse.PokemonAbilitySlot(new NamedApiResource("static", null), false, 1)),
                List.of(new PokemonApiResponse.PokemonStatSlot(35, 0, new NamedApiResource("hp", null))),
                new PokemonApiResponse.PokemonSprites(
                        "https://img.test/pikachu.png",
                        new PokemonApiResponse.PokemonSpriteOther(
                                new PokemonApiResponse.PokemonArtwork("https://img.test/pikachu-art.png")
                        )
                )
        );

        PokemonDetailResponse response = mapper.toDetail(pokemon, true);

        assertThat(response.id()).isEqualTo(25);
        assertThat(response.name()).isEqualTo("pikachu");
        assertThat(response.types()).containsExactly("electric");
        assertThat(response.abilities()).containsExactly(new PokemonAbilityResponse("static", false));
        assertThat(response.stats()).containsExactly(new PokemonStatResponse("hp", 35));
        assertThat(response.favorite()).isTrue();
    }

    @Test
    void extractsPokemonIdFromResourceUrl() {
        PokemonSummaryResponse response = mapper.toSummary(
                new NamedApiResource("bulbasaur", "https://pokeapi.co/api/v2/pokemon/1/"),
                false
        );

        assertThat(response).isEqualTo(new PokemonSummaryResponse(1, "bulbasaur", false));
    }
}
