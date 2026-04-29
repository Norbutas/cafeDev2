package com.example.giovani.controllers;

import com.example.giovani.dto.ClienteRequestDTO;
import com.example.giovani.dto.ClienteResponseDTO;
import com.example.giovani.services.ClienteService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController // [cite: 226]
@RequestMapping("/clientes") // [cite: 227]
public class ClienteController {
    private final ClienteService service; // [cite: 229]

    public ClienteController(ClienteService service) { // [cite: 230]
        this.service = service; // [cite: 231]
    }

    @PostMapping // [cite: 233]
    public ClienteResponseDTO salvar(@RequestBody ClienteRequestDTO cliente) { // [cite: 234]
        return service.salvar(cliente); // [cite: 236]
    }

    @GetMapping("/{id}") // [cite: 237]
    public ClienteResponseDTO buscaporld(@PathVariable Long id) { // [cite: 238]
        return service.getClienteById(id); // [cite: 240]
    }

    @GetMapping // [cite: 241]
    public List<ClienteResponseDTO> listar() { // [cite: 242]
        return service.listar(); // [cite: 244]
    }
}