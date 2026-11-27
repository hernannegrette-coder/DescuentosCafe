package logica;

/**
 * Interfaz funcional: tiene un solo método abstracto, así que se puede
 * implementar con una expresión lambda.
 */
@FunctionalInterface
public interface CalculoDescuento {

    /** Recibe el total de la compra y devuelve cuánto dinero se descuenta. */
    double calcular(double total);
}
