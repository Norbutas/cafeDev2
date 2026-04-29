package com.example.giovani.repositories;

import com.example.giovani.entities.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    // Query Method exigido
    java.util.List<Cliente> findByNomeContainingIgnoreCase(String nome);
}