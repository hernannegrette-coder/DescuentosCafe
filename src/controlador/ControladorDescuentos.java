package controlador;

import datos.GestorBD;
import java.util.Locale;
import logica.ServicioDescuento;

/**
 * Controlador del patrón MVC: recibe lo que escribió el usuario, lo valida,
 * llama a la lógica (modelo) y devuelve el texto que la vista debe mostrar.
 * No usa ninguna clase de Swing, así que se puede probar sin abrir ventanas.
 */
public class ControladorDescuentos {

    private final ServicioDescuento servicio;
    private final GestorBD baseDatos;

    public ControladorDescuentos(ServicioDescuento servicio, GestorBD baseDatos) {
        this.servicio = servicio;
        this.baseDatos = baseDatos;
    }

    /** Mensaje del intento de conexión a la base de datos (éxito o error claro). */
    public String verificarConexion() {
        return baseDatos.probarConexion();
    }

    /** Mensaje con el resultado, o con el error si el monto no es válido. */
    public String calcular(String textoMonto) {
        if (textoMonto == null || textoMonto.isBlank()) {
            return "Error: escribe un monto antes de calcular.";
        }
        double monto;
        try {
            // Se acepta "12,50" y "12.50"
            monto = Double.parseDouble(textoMonto.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            return "Error: \"" + textoMonto.trim() + "\" no es un número válido.";
        }
        if (Double.isNaN(monto) || Double.isInfinite(monto)) {
            return "Error: el monto no es un número válido.";
        }
        try {
            ServicioDescuento.Resultado r = servicio.calcular(monto);
            return String.format(Locale.US,
                    "Total: $%.2f | Descuento: $%.2f (%s) | Total final: $%.2f",
                    r.total(), r.descuento(), r.regla(), r.totalFinal());
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage() + ".";
        }
    }
}
