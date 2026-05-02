package dev.portfolio.pokeapi.pokemon;

import dev.portfolio.pokeapi.external.pokeapi.PokeApiClient;
import dev.portfolio.pokeapi.external.pokeapi.PokemonApiResponse;
import dev.portfolio.pokeapi.favorites.FavoritePokemon;
import dev.portfolio.pokeapi.favorites.FavoritePokemonRepository;
import java.util.List;
import java.util.Locale;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
class PokemonService {

    private static final int SEARCH_POOL_SIZE = 300;

    private final PokeApiClient pokeApiClient;
    private final FavoritePokemonRepository favoriteRepository;
    private final PokemonMapper mapper;

    PokemonService(PokeApiClient pokeApiClient, FavoritePokemonRepository favoriteRepository, PokemonMapper mapper) {
        this.pokeApiClient = pokeApiClient;
        this.favoriteRepository = favoriteRepository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    PokemonDetailResponse getPokemon(String identifier) {
        PokemonApiResponse pokemon = pokeApiClient.getPokemon(identifier);
        return mapper.toDetail(pokemon, favoriteRepository.existsById(pokemon.id()));
    }

    @Transactional(readOnly = true)
    List<PokemonSummaryResponse> searchPokemon(String query, int limit) {
        String normalizedQuery = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);

        return pokeApiClient.listPokemon(SEARCH_POOL_SIZE, 0).results().stream()
                .filter(result -> normalizedQuery.isBlank() || result.name().contains(normalizedQuery))
                .limit(limit)
                .map(result -> {
                    PokemonSummaryResponse summary = mapper.toSummary(result, false);
                    return new PokemonSummaryResponse(
                            summary.id(),
                            summary.name(),
                            summary.id() != null && favoriteRepository.existsById(summary.id())
                    );
                })
                .toList();
    }

    @Transactional(readOnly = true)
    List<FavoritePokemonResponse> getFavorites() {
        return favoriteRepository.findAllByOrderByCreatedAtDesc().stream()
                .map(mapper::toFavoriteResponse)
                .toList();
    }

    @Transactional
    FavoritePokemonResponse addFavorite(Integer pokemonId) {
        return favoriteRepository.findById(pokemonId)
                .map(mapper::toFavoriteResponse)
                .orElseGet(() -> {
                    PokemonApiResponse pokemon = pokeApiClient.getPokemon(String.valueOf(pokemonId));
                    FavoritePokemon favorite = mapper.toFavorite(pokemon);
                    return mapper.toFavoriteResponse(favoriteRepository.save(favorite));
                });
    }

    @Transactional
    void removeFavorite(Integer pokemonId) {
        favoriteRepository.deleteById(pokemonId);
    }
}
