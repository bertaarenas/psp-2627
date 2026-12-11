package com.pokemon_backend.infraestructura;
import org.springframework.jdbc.core.JdbcTemplate;
import javax.sql.DataSource;
import java.io.IOException;
public class Main {
    public static void main(String[] args) throws IOException {

        DataSource dataSource = new SqliteDataSourceConfig().dataSource();
        JdbcTemplate template = new JdbcTemplate();
        Repositorio repositorio = new Repositorio(template);
        repositorio.init();
        PokemonController controller = new PokemonController(repositorio);

        template.execute("DELETE FROM pokemon");

        Pokemon pokemon1 = new Pokemon(1, "Pikachu", "Electric", 112, 35, 60);
        Pokemon pokemon2 = new Pokemon(2, "Charizard", "Fire", 240, 78, 84);

        controller.create(pokemon1);
        cont

        Pokemon leido1 = controller.getById(1);
    }
}

