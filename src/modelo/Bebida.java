package modelo;

/** Bebida de la cafetería (café, jugo, té...). Hereda nombre y precio de Producto. */
public class Bebida extends Producto {

    private final String tamano; // "Pequeño", "Mediano", "Grande"

    public Bebida(String nombre, double precio, String tamano) {
        super(nombre, precio);
        this.tamano = tamano;
    }

    public String getTamano() {
        return tamano;
    }

    @Override
    public String getCategoria() {
        return "Bebida";
    }

    @Override
    public String descripcion() {
        return super.descripcion() + " - tamaño " + tamano;
    }
}
