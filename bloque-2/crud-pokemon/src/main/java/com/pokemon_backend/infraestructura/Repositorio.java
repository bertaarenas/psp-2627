package com.pokemon_backend.infraestructura;
import org.springframework.jdbc.core.JdbcTemplate;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;
@Repository
public class Repositorio {

    private final JdbcTemplate jdbcTemplate;

    public Repositorio(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @PostConstruct
    public void init() {
        jdbcTemplate.execute("CREATE TABLE IF NOT EXISTS pokemon (" + "id INTEGER PRIMARY KEY, " + "name TEXT NOT NULL, " + "type TEXT NOT NULL, " + "base_experience INTEGER, " + "pokemon_order INTEGER, " + "weight INTEGER)");
    }

    public void crearPokemon (Pokemon pokemon) {
        String sql = "INSERT INTO pokemon (id, name, type, base_experience, pokemon_order, weight) " + "VALUES (?, ?, ?, ?, ?, ?)";

        jdbcTemplate.update(sql, pokemon.getId(), pokemon.getName(), pokemon.getType(), pokemon.getBaseExperience(), pokemon.getOrder(), pokemon.getWeight());
    }

    public Pokemon getById(int id) {
        String sql = "SELECT * FROM pokemon WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> convertirFila(rs), id);
    }

    public List<Pokemon> getAll () {
        String sql = "SELECT * FROM pokemon";
        return jdbcTemplate.query(sql, (rs, rowNum) -> convertirFila(rs));
    }

    public void update (Pokemon pokemon) {
        String sql = "UPDATE pokemon SET name = ?, type = ?, base_experience = ?, pokemon_order = ?, weight = ? WHERE id = ?";
        jdbcTemplate.update(sql, pokemon.getName(), pokemon.getType(), pokemon.getBaseExperience(), pokemon.getOrder(), pokemon.getWeight(), pokemon.getId());
    }

    public void delete (int id) {
        String sql = "DELETE FROM pokemon WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }

    private Pokemon convertirFila(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String name = rs.getString("name");
        String type = rs.getString("type");
        int baseExperience = rs.getInt("base_experience");
        int order = rs.getInt("pokemon_order");
        int weight = rs.getInt("weight");

        return new Pokemon(id, name, type, baseExperience, order, weight);
    }



}
