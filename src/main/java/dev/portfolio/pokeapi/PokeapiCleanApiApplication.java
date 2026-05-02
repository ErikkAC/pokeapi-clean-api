package dev.portfolio.pokeapi;

import dev.portfolio.pokeapi.config.PokeApiProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
@EnableConfigurationProperties(PokeApiProperties.class)
public class PokeapiCleanApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(PokeapiCleanApiApplication.class, args);
    }
}
