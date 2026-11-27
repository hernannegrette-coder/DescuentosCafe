package modelo;

/**
 * Contrato para cualquier regla de descuento.
 *
 * Principio abierto/cerrado (la O de SOLID): para agregar una regla nueva
 * (por ejemplo "10 % los martes") se crea otra clase que implemente esta
 * interfaz; el resto del código no se toca.
 */
public interface ReglaDescuento {

    /** Nombre corto de la regla, para mostrarlo en pantalla. */
    String getNombre();

    /** Valor en dinero que se descuenta del total. Devuelve 0 si la regla no aplica. */
    double calcularDescuento(double total);

    /** Total ya con el descuento aplicado. */
    default double aplicar(double total) {
        return total - calcularDescuento(total);
    }
}
