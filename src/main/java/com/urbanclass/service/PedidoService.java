package com.urbanclass.service;

import com.urbanclass.model.ItemCarrito;
import com.urbanclass.model.Pedido;
import com.urbanclass.model.Cliente;
import com.urbanclass.repository.PedidoRepository;
import com.urbanclass.repository.ClienteRepository;
import com.urbanclass.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepo;
    private final ClienteRepository clienteRepo;

    public PedidoService(PedidoRepository pedidoRepo, ClienteRepository clienteRepo) {
        this.pedidoRepo = pedidoRepo;
        this.clienteRepo = clienteRepo;
    }

    public Pedido crearPedido(Integer clienteId, List<ItemCarrito> items) {
        Cliente cliente = clienteRepo.findById(clienteId)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado: " + clienteId));
        Pedido pedido = new Pedido(cliente, items);
        pedido.setTotal(pedido.calcularTotal());
        return pedidoRepo.save(pedido);
    }

    public Pedido buscar(Long id) {
        return pedidoRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado: " + id));
    }

    public List<Pedido> listar() { return pedidoRepo.findAll(); }
}

