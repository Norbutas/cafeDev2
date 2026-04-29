package com.example.giovani.services;

import com.example.giovani.dto.PedidoRequestDTO;
import com.example.giovani.entities.Cliente;
import com.example.giovani.entities.Pedido;
import com.example.giovani.repositories.ClienteRepository;
import com.example.giovani.repositories.PedidosRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class PedidoService {
    private final PedidosRepository pedidosRepository;
    private final ClienteRepository clienteRepository;

    public PedidoService(PedidosRepository pedidosRepository, ClienteRepository clienteRepository) {
        this.pedidosRepository = pedidosRepository;
        this.clienteRepository = clienteRepository;
    }

    public void salvar(PedidoRequestDTO dto) {
        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        Pedido pedido = new Pedido();
        pedido.setDescricao(dto.getDescricao());
        pedido.setValorTotal(dto.getValor().floatValue());
        pedido.setDataPedido(LocalDate.now());
        pedido.setCliente(cliente);
        pedidosRepository.save(pedido);
    }

    public void editar(Long id, PedidoRequestDTO dto) {
        Pedido pedido = pedidosRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        pedido.setDescricao(dto.getDescricao());
        pedido.setValorTotal(dto.getValor().floatValue());
        pedido.setCliente(cliente);
        pedido.setModificado(true);
        pedidosRepository.save(pedido);
    }

    public List<Pedido> listar() {
        return pedidosRepository.findAll();
    }
}