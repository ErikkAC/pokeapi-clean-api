package dev.portfolio.pokeapi.pokemon;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import java.util.List;
import org.springframework.validation.annotation.Validated;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/api/v1")
class PokemonController {

    private final PokemonService pokemonService;

    PokemonController(PokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }

    @GetMapping("/pokemon/{identifier}")
    PokemonDetailResponse getPokemon(@PathVariable String identifier) {
        return pokemonService.getPokemon(identifier);
    }

    @GetMapping("/pokemon")
    List<PokemonSummaryResponse> searchPokemon(
            @RequestParam(defaultValue = "") String query,
            @RequestParam(defaultValue = "20") @Min(1) @Max(100) int limit
    ) {
        return pokemonService.searchPokemon(query, limit);
    }

    @GetMapping("/favorites")
    List<FavoritePokemonResponse> getFavorites() {
        return pokemonService.getFavorites();
    }

    @PutMapping("/favorites/{pokemonId}")
    FavoritePokemonResponse addFavorite(@PathVariable @Min(1) Integer pokemonId) {
        return pokemonService.addFavorite(pokemonId);
    }

    @DeleteMapping("/favorites/{pokemonId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void removeFavorite(@PathVariable @Min(1) Integer pokemonId) {
        pokemonService.removeFavorite(pokemonId);
    }
}
