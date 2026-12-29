package com.pokedex.service;

import com.pokedex.model.Entrenador;
import com.pokedex.repository.EntrenadorRepository;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class EntrenadorService {

    private final EntrenadorRepository entrenadorRepository;

    public EntrenadorService(EntrenadorRepository entrenadorRepository) {
        this.entrenadorRepository = entrenadorRepository;
    }

    public List<Entrenador> listar() {
        return entrenadorRepository.findAll(Sort.by("nombre"));
    }
}