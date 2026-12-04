package com.pokemon_backend.infraestructura;
import org.springframework.jdbc.core.JdbcTemplate;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
public class Repositorio {

    private final JdbcTemplate jdbcTemplate;

    public Repositorio(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void init() {
        jdbcTemplate.execute("CREATE TABLE IF NOT EXISTS pokemon (" + "id INTEGER PRIMARY KEY, " + "name TEXT NOT NULL, " + "type TEXT NOT NULL, " + "base_experience INTEGER, " + "pokemon_order INTEGER, " + "weight INTEGER)");
    }

    public void crearPokemon(Pokemon pokemon) {
        String sql = "INSERT INTO pokemon (id, name, type, base_experience, pokemon_order, weight) " + "VALUES (?, ?, ?, ?, ?, ?)";

        jdbcTemplate.update(sql, pokemon.getId(), pokemon.getName(), pokemon.getType(), pokemon.getBaseExperience(), pokemon.getOrder(), pokemon.getWeight());
    }

    public List<Pokemon> getPokemons() {
        String sql = "SELECT * FROM pokemon";

        return jdbcTemplate.query(sql, );
    }

}
