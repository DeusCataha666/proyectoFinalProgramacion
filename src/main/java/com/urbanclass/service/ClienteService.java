package com.urbanclass.service;

import com.urbanclass.model.Cliente;
import com.urbanclass.repository.ClienteRepository;
import com.urbanclass.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repo;

    public ClienteService(ClienteRepository repo) { this.repo = repo; }

    public Cliente crear(Cliente c) { return repo.save(c); }

    public Cliente buscar(int id) {
        return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado: " + id));
    }

    public List<Cliente> listar() { return repo.findAll(); }
}

