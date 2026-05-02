package dev.portfolio.pokeapi.external.pokeapi;

import dev.portfolio.pokeapi.shared.error.ExternalApiException;
import dev.portfolio.pokeapi.shared.error.ResourceNotFoundException;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Component
public class PokeApiClient {

    private final RestClient restClient;

    public PokeApiClient(RestClient pokeApiRestClient) {
        this.restClient = pokeApiRestClient;
    }

    @Cacheable(cacheNames = "pokemon", key = "#identifier.toLowerCase()")
    public PokemonApiResponse getPokemon(String identifier) {
        try {
            return restClient.get()
                    .uri("/pokemon/{identifier}", identifier.toLowerCase())
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, (request, response) -> {
                        throw new ResourceNotFoundException("Pokemon '%s' was not found".formatted(identifier));
                    })
                    .onStatus(HttpStatusCode::is5xxServerError, (request, response) -> {
                        throw new ExternalApiException("PokeAPI is currently unavailable");
                    })
                    .body(PokemonApiResponse.class);
        } catch (RestClientException exception) {
            throw new ExternalApiException("Could not fetch Pokemon data", exception);
        }
    }

    @Cacheable(cacheNames = "pokemon-list", key = "#limit + '-' + #offset")
    public PokemonListApiResponse listPokemon(int limit, int offset) {
        try {
            return restClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/pokemon")
                            .queryParam("limit", limit)
                            .queryParam("offset", offset)
                            .build())
                    .retrieve()
                    .body(PokemonListApiResponse.class);
        } catch (RestClientException exception) {
            throw new ExternalApiException("Could not fetch Pokemon list", exception);
        }
    }
}
