package com.proyectofinal.api_proyectofinal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyectofinal.api_proyectofinal.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {
}
