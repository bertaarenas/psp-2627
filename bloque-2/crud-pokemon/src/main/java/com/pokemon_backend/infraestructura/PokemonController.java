package com.pokemon_backend.infraestructura;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/pokemon")
public class PokemonController {

    private final Repositorio repositorio;

    public PokemonController(Repositorio repositorio) {
        this.repositorio = repositorio;
    }

    @GetMapping
    public List<Pokemon> getAll() {
        return repositorio.getAll();
    }

    @GetMapping("/{id}")
    public Pokemon getById(@PathVariable int id) {
        return repositorio.getById(id);
    }

    @PostMapping
    public Pokemon create(@RequestBody Pokemon pokemon) {
        repositorio.crearPokemon(pokemon);
        return pokemon;
    }

    @PutMapping("/{id}")
    public Pokemon update(@PathVariable int id, @RequestBody Pokemon pokemon) {
        pokemon.setId(id);
        repositorio.update(pokemon);
        return pokemon;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        repositorio.delete(id);
    }
}