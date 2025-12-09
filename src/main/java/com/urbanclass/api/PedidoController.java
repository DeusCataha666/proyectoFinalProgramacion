package com.urbanclass.api;

import com.urbanclass.dto.CreatePedidoRequest;
import com.urbanclass.model.ItemCarrito;
import com.urbanclass.model.Producto;
import com.urbanclass.model.Pedido;
import com.urbanclass.service.ProductoService;
import com.urbanclass.service.PedidoService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;
    private final ProductoService productoService;

    public PedidoController(PedidoService pedidoService, ProductoService productoService) {
        this.pedidoService = pedidoService;
        this.productoService = productoService;
    }

    @PostMapping
    public Pedido crear(@RequestBody CreatePedidoRequest req) {
        List<ItemCarrito> items = new ArrayList<>();
        if (req.getItems() != null) {
            req.getItems().forEach(i -> {
                Producto p = productoService.buscar(i.getProductoId());
                items.add(new ItemCarrito(p, i.getCantidad()));
            });
        }
        return pedidoService.crearPedido(req.getClienteId(), items);
    }

    @GetMapping("/{id}")
    public Pedido get(@PathVariable Long id) { return pedidoService.buscar(id); }

    @GetMapping
    public List<Pedido> listar() { return pedidoService.listar(); }
}

