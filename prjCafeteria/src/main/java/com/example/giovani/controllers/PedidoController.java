package com.example.giovani.controllers;

import com.example.giovani.dto.PedidoRequestDTO;
import com.example.giovani.entities.Pedido;
import com.example.giovani.services.PedidoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @PostMapping
    public String salvar(@Valid @RequestBody PedidoRequestDTO dto) {
        service.salvar(dto);
        return "Pedido criado!";
    }

    @PutMapping("/{id}")
    public String editar(@PathVariable Long id, @Valid @RequestBody PedidoRequestDTO dto) {
        service.editar(id, dto);
        return "Pedido atualizado!";
    }

    @GetMapping
    public List<Pedido> listar() {
        return service.listar();
    }
}