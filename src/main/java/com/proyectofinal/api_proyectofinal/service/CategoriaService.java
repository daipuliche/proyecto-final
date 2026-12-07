package com.proyectofinal.api_proyectofinal.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.proyectofinal.api_proyectofinal.model.Categoria;
import com.proyectofinal.api_proyectofinal.repository.CategoriaRepository;

@Service
public class CategoriaService {

    private final CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }

    // GET /categorias
    public List<Categoria> listarTodas() {
        return repository.findAll();
    }
}
