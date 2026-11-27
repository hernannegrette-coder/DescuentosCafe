package logica;

import modelo.ReglaDescuento;

/**
 * Regla de descuento cuyo cálculo se entrega como lambda (CalculoDescuento).
 * Así se pueden crear reglas nuevas sin escribir una clase por cada una.
 */
public class ReglaPorMonto implements ReglaDescuento {

    private final String nombre;
    private final CalculoDescuento calculo;

    public ReglaPorMonto(String nombre, CalculoDescuento calculo) {
        this.nombre = nombre;
        this.calculo = calculo;
    }

    /**
     * Regla del enunciado: si el total es mayor a $10 se descuenta el 15 %;
     * en caso contrario el descuento es 0 %.
     */
    public static ReglaPorMonto reglaEstandar() {
        CalculoDescuento quincePorCiento = total -> total > 10 ? total * 0.15 : 0.0;
        return new ReglaPorMonto("15 % si el total supera $10", quincePorCiento);
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public double calcularDescuento(double total) {
        double descuento = calculo.calcular(total);
        // Por seguridad, el descuento nunca puede ser negativo ni mayor que el total.
        return Math.max(0, Math.min(descuento, total));
    }
}
