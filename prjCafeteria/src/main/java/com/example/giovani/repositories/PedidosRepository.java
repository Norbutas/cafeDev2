package com.example.giovani.repositories;

import com.example.giovani.entities.Pedido; // CORREÇÃO #5 [cite: 181]
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidosRepository extends JpaRepository<Pedido, Long> { // CORREÇÃO #5 [cite: 182]
}