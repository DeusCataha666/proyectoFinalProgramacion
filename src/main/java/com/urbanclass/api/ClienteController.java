package com.urbanclass.api;

import com.urbanclass.model.Cliente;
import com.urbanclass.service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteService service;

    public ClienteController(ClienteService service) { this.service = service; }

    @PostMapping
    public Cliente crear(@RequestBody Cliente c) { return service.crear(c); }

    @GetMapping("/{id}")
    public Cliente get(@PathVariable int id) { return service.buscar(id); }

    @GetMapping
    public List<Cliente> listar() { return service.listar(); }
}

