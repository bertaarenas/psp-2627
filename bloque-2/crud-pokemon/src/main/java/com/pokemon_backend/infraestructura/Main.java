package com.pokemon_backend.infraestructura;
import javax.sql.DataSource;
public class Main {
    public static void main(String[] args) {
        System.out.println("Hola pokemon");

        DataSource dataSource = new SqliteDataSourceConfig().dataSource();

        Pokemon pokemon = new Pokemon(25, "Pikachu", "electric", 112, 35, 60);




    }
}

