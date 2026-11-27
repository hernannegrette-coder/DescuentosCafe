package logica;

import java.util.ArrayList;
import java.util.List;
import modelo.ReglaDescuento;

/**
 * Aplica las reglas registradas y se queda con la que da el mayor descuento.
 * No conoce ninguna regla concreta, solo la interfaz ReglaDescuento; por eso
 * se pueden agregar reglas nuevas sin modificar esta clase.
 */
public class ServicioDescuento {

    /** Resultado de un cálculo, listo para mostrar en cualquier vista. */
    public record Resultado(double total, double descuento, double totalFinal, String regla) { }

    private final List<ReglaDescuento> reglas = new ArrayList<>();

    public void agregarRegla(ReglaDescuento regla) {
        if (regla == null) {
            throw new IllegalArgumentException("La regla no puede ser nula");
        }
        reglas.add(regla);
    }

    public Resultado calcular(double total) {
        if (total < 0) {
            throw new IllegalArgumentException("El monto no puede ser negativo");
        }
        double mejorDescuento = 0;
        String mejorRegla = "Sin descuento";
        for (ReglaDescuento regla : reglas) {
            double descuento = regla.calcularDescuento(total);
            if (descuento > mejorDescuento) {
                mejorDescuento = descuento;
                mejorRegla = regla.getNombre();
            }
        }
        return new Resultado(total, mejorDescuento, total - mejorDescuento, mejorRegla);
    }
}
