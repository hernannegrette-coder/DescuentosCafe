package modelo;

import java.util.Locale;

/**
 * Clase base de todo lo que se vende en la cafetería.
 * Es abstracta porque no tiene sentido crear un "producto" genérico:
 * siempre es una bebida o una comida.
 */
public abstract class Producto {

    private final String nombre;
    private final double precio;

    protected Producto(String nombre, double precio) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del producto no puede estar vacío");
        }
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    /** Cada subclase dice a qué categoría pertenece (polimorfismo). */
    public abstract String getCategoria();

    /** Texto para mostrar el producto; las subclases lo amplían con sus datos propios. */
    public String descripcion() {
        return String.format(Locale.US, "%s [%s] - $%.2f", nombre, getCategoria(), precio);
    }
}
