package com.urbanclass.service;

import com.urbanclass.model.ItemCarrito;
import com.urbanclass.model.Producto;
import com.urbanclass.repository.ItemCarritoRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarritoService {

    // Para demo usaremos un carrito 'temporal' por instancia del servicio;
    // en una app real asociarías carrito a un usuario (persistente).
    private final List<ItemCarrito> items = new ArrayList<>();
    private final ItemCarritoRepository itemRepo;

    public CarritoService(ItemCarritoRepository itemRepo) {
        this.itemRepo = itemRepo;
    }

    public List<ItemCarrito> listarItems() {
        return new ArrayList<>(items);
    }

    public ItemCarrito agregarProducto(Producto producto, int cantidad) {
        for (ItemCarrito it : items) {
            if (it.getProducto().getCodigo().equals(producto.getCodigo())) {
                it.setCantidad(it.getCantidad() + cantidad);
                return it;
            }
        }
        ItemCarrito nuevo = new ItemCarrito(producto, cantidad);
        items.add(nuevo);
        return nuevo;
    }

    public boolean eliminar(Long itemId) {
        return items.removeIf(i -> i.getId() != null && i.getId().equals(itemId));
    }

    public void vaciar() {
        items.clear();
    }

    public double calcularSubtotal() {
        return items.stream().mapToDouble(ItemCarrito::getSubtotal).sum();
    }
}

