package com.pokedex.controller;

import com.pokedex.dto.PokemonRequest;
import com.pokedex.model.Pokemon;
import com.pokedex.service.PokemonService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import com.pokedex.dto.NivelRequest;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
@RestController
@RequestMapping("/api/pokemon")
public class PokemonController {

    private final PokemonService pokemonService;

    public PokemonController(PokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }

    @GetMapping
    public List<Pokemon> listar() {
        return pokemonService.listar();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Pokemon registrar(@Valid @RequestBody PokemonRequest datos) {
        return pokemonService.registrar(datos);
    }
    @PatchMapping("/{id}/nivel")
    public Pokemon editarNivel(@PathVariable Long id, @Valid @RequestBody NivelRequest datos) {
        return pokemonService.editarNivel(id, datos.nivel());
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        pokemonService.eliminar(id);
    }
}