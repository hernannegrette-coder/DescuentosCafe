package modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Conjunto de productos que pide un cliente. Calcula el total sin importar el tipo de producto. */
public class Pedido {

    private final List<Producto> productos = new ArrayList<>();

    public void agregar(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo");
        }
        productos.add(producto);
    }

    public List<Producto> getProductos() {
        return Collections.unmodifiableList(productos);
    }

    /** Suma los precios; funciona igual para Bebida y Comida porque ambas son Producto. */
    public double getTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.getPrecio();
        }
        return total;
    }
}
