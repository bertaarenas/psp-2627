package com.pokemon_backend.infraestructura;
import org.springframework.jdbc.core.JdbcTemplate;
import javax.sql.DataSource;
import java.io.IOException;
public class Main {
    public static void main(String[] args) throws IOException {

        System.out.println("Hola pokemon");

        DataSource dataSource = new SqliteDataSourceConfig().dataSource();
        JdbcTemplate template = new JdbcTemplate(dataSource);
        Repositorio repositorio = new Repositorio(template);
        repositorio.init();

        template.execute("DELETE FROM pokemon");

        Pokemon pokemon1 = new Pokemon(1, "Pikachu", "Electric", 112, 35, 60);
        Pokemon pokemon2 = new Pokemon(2, "Charizard", "Fire", 240, 78, 84);
        repositorio.crearPokemon(pokemon1);
        repositorio.crearPokemon(pokemon2);

        Pokemon leido1 = repositorio.getById(1);
        Pokemon leido2 = repositorio.getById(2);
        System.out.println("Pokemon 1 igual?: " + pokemon1.toString().equals(leido1.toString()));
        System.out.println("Pokemon 2 igual?: " + pokemon2.toString().equals(leido2.toString()));

        for (Pokemon pokemon : repositorio.getAll()) {
            System.out.println(pokemon);
        }
    }
}