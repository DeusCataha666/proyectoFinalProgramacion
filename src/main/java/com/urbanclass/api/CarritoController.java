package com.urbanclass.api;

import com.urbanclass.model.ItemCarrito;
import com.urbanclass.model.Producto;
import com.urbanclass.service.CarritoService;
import com.urbanclass.service.ProductoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carrito")
public class CarritoController {

    private final CarritoService carritoService;
    private final ProductoService productoService;

    public CarritoController(CarritoService carritoService, ProductoService productoService) {
        this.carritoService = carritoService;
        this.productoService = productoService;
    }

    @GetMapping
    public List<ItemCarrito> listar() { return carritoService.listarItems(); }

    @PostMapping("/add")
    public ItemCarrito add(@RequestParam Integer productoId, @RequestParam int cantidad) {
        Producto p = productoService.buscar(productoId);
        return carritoService.agregarProducto(p, cantidad);
    }

    @DeleteMapping("/vaciar")
    public ResponseEntity<?> vaciar() {
        carritoService.vaciar();
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/subtotal")
    public double subtotal() {
        return carritoService.calcularSubtotal();
    }
}

