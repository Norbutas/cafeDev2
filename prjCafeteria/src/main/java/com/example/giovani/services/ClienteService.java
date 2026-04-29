package com.example.giovani.services;

import com.example.giovani.dto.ClienteRequestDTO;
import com.example.giovani.dto.ClienteResponseDTO;
import com.example.giovani.entities.Cliente;
import com.example.giovani.repositories.ClienteRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service // [cite: 191]
public class ClienteService {
    private final ClienteRepository clienterepository; // [cite: 193]

    public ClienteService(ClienteRepository clienterepository) { // [cite: 194]
        this.clienterepository = clienterepository; // [cite: 196]
    }

    public ClienteResponseDTO salvar(ClienteRequestDTO dto) { // [cite: 197]
        Cliente cliente = new Cliente(); // [cite: 199]
        cliente.setNome(dto.getNome()); // [cite: 200]
        cliente.setEmail(dto.getEmail()); // [cite: 201]
        Cliente salvo = clienterepository.save(cliente); // [cite: 202]
        return new ClienteResponseDTO(salvo.getId(), salvo.getNome(), salvo.getEmail()); // [cite: 203]
    }

    public ClienteResponseDTO getClienteById(Long id) { // [cite: 204]
        Cliente cliente = clienterepository.findById(id) // [cite: 206]
            .orElseThrow(() -> new RuntimeException("Cliente não encontrado")); // [cite: 207]
        return new ClienteResponseDTO(cliente.getId(), cliente.getNome(), cliente.getEmail()); // [cite: 208]
    }

    public List<ClienteResponseDTO> listar() { // [cite: 209]
        return clienterepository.findAll().stream() // [cite: 210]
            .map(c -> new ClienteResponseDTO(c.getId(), c.getNome(), c.getEmail())) // [cite: 211]
            .collect(Collectors.toList()); // [cite: 214]
    }
}