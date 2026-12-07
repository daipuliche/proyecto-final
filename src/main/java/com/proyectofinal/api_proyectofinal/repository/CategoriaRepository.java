package com.proyectofinal.api_proyectofinal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyectofinal.api_proyectofinal.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
}