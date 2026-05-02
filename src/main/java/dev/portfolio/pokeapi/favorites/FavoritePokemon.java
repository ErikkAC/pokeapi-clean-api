package dev.portfolio.pokeapi.favorites;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.time.Instant;

@Entity
public class FavoritePokemon {

    @Id
    private Integer pokemonId;

    @Column(nullable = false, length = 80)
    private String name;

    @Column(length = 255)
    private String spriteUrl;

    @Column(length = 40)
    private String firstType;

    @Column(nullable = false)
    private Instant createdAt;

    protected FavoritePokemon() {
    }

    public FavoritePokemon(Integer pokemonId, String name, String spriteUrl, String firstType, Instant createdAt) {
        this.pokemonId = pokemonId;
        this.name = name;
        this.spriteUrl = spriteUrl;
        this.firstType = firstType;
        this.createdAt = createdAt;
    }

    public Integer getPokemonId() {
        return pokemonId;
    }

    public String getName() {
        return name;
    }

    public String getSpriteUrl() {
        return spriteUrl;
    }

    public String getFirstType() {
        return firstType;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
