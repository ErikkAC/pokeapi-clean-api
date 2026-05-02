package dev.portfolio.pokeapi.favorites;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FavoritePokemonRepository extends JpaRepository<FavoritePokemon, Integer> {

    List<FavoritePokemon> findAllByOrderByCreatedAtDesc();
}
