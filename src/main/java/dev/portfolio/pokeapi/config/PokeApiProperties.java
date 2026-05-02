package dev.portfolio.pokeapi.config;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.Duration;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "pokeapi")
public record PokeApiProperties(
        @NotBlank String baseUrl,
        @NotNull Duration timeout
) {
}
