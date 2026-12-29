package com.pokedex.service;

import com.pokedex.dto.PokemonRequest;
import com.pokedex.exception.RecursoNoEncontradoException;
import com.pokedex.model.Entrenador;
import com.pokedex.model.Pokemon;
import com.pokedex.repository.EntrenadorRepository;
import com.pokedex.repository.PokemonRepository;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class PokemonService {

    private final PokemonRepository pokemonRepository;
    private final EntrenadorRepository entrenadorRepository;

    public PokemonService(PokemonRepository pokemonRepository, EntrenadorRepository entrenadorRepository) {
        this.pokemonRepository = pokemonRepository;
        this.entrenadorRepository = entrenadorRepository;
    }

    public List<Pokemon> listar() {
        return pokemonRepository.findAll(Sort.by("id"));
    }

    public Pokemon registrar(PokemonRequest datos) {
        Entrenador entrenador = entrenadorRepository.findById(datos.entrenadorId())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe el entrenador con id " + datos.entrenadorId()));

        Pokemon pokemon = new Pokemon();
        pokemon.setNombre(datos.nombre());
        pokemon.setTipo(datos.tipo());
        pokemon.setTipoSecundario(datos.tipoSecundario());
        pokemon.setDescripcion(datos.descripcion());
        pokemon.setImagenUrl(datos.imagenUrl());
        pokemon.setNivel(datos.nivel());
        pokemon.setHp(datos.hp() == null ? 100 : datos.hp());
        pokemon.setFechaCaptura(datos.fechaCaptura());
        pokemon.setEntrenador(entrenador);

        return pokemonRepository.save(pokemon);
    }
        public Pokemon editarNivel(Long id, Integer nivel) {
        Pokemon pokemon = buscarPorId(id);
        pokemon.setNivel(nivel);
        return pokemonRepository.save(pokemon);
    }
        public void eliminar(Long id) {
        Pokemon pokemon = buscarPorId(id);
        pokemonRepository.delete(pokemon);
    }

    private Pokemon buscarPorId(Long id) {
        return pokemonRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe el Pokémon con id " + id));
    }

}