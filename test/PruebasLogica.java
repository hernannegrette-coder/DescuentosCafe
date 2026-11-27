import logica.ReglaPorMonto;
import logica.ServicioDescuento;
import modelo.Bebida;
import modelo.Comida;
import modelo.Pedido;
import modelo.ReglaDescuento;

/** Pruebas simples sin JUnit. Se ejecutan con: java -cp out PruebasLogica */
public class PruebasLogica {

    private static int fallos = 0;

    private static void verificar(boolean condicion, String descripcion) {
        System.out.println((condicion ? "OK     " : "FALLÓ  ") + descripcion);
        if (!condicion) {
            fallos++;
        }
    }

    private static boolean casiIgual(double a, double b) {
        return Math.abs(a - b) < 0.0001;
    }

    public static void main(String[] args) {
        ServicioDescuento servicio = new ServicioDescuento();
        servicio.agregarRegla(ReglaPorMonto.reglaEstandar());

        // Regla de la lambda: > $10 -> 15 %, si no -> 0 %
        verificar(casiIgual(servicio.calcular(20).totalFinal(), 17.0), "total 20 -> final 17.00");
        verificar(casiIgual(servicio.calcular(10).totalFinal(), 10.0), "total 10 (borde) -> sin descuento");
        verificar(casiIgual(servicio.calcular(10.01).descuento(), 10.01 * 0.15), "total 10.01 -> 15 %");
        verificar(casiIgual(servicio.calcular(0).totalFinal(), 0.0), "total 0 -> 0");
        verificar("Sin descuento".equals(servicio.calcular(5).regla()), "total 5 -> regla 'Sin descuento'");

        // Abierto/cerrado: regla nueva sin tocar ServicioDescuento
        servicio.agregarRegla(new ReglaPorMonto("30 % si supera $100", t -> t > 100 ? t * 0.30 : 0));
        verificar(casiIgual(servicio.calcular(200).totalFinal(), 140.0), "regla nueva: total 200 -> final 140");
        verificar(casiIgual(servicio.calcular(20).totalFinal(), 17.0), "regla nueva no cambia el caso de 20");

        // Validación
        boolean lanzo = false;
        try {
            servicio.calcular(-1);
        } catch (IllegalArgumentException e) {
            lanzo = true;
        }
        verificar(lanzo, "monto negativo lanza IllegalArgumentException");

        // Un descuento mal definido no puede dar total negativo
        ReglaDescuento abusiva = new ReglaPorMonto("abusiva", t -> t * 5);
        verificar(casiIgual(abusiva.aplicar(10), 0.0), "descuento mayor al total se limita al total");

        // Herencia y polimorfismo
        Pedido pedido = new Pedido();
        pedido.agregar(new Bebida("Café espresso", 3.50, "Mediano"));
        pedido.agregar(new Comida("Croissant", 2.75, true));
        verificar(casiIgual(pedido.getTotal(), 6.25), "Pedido suma Bebida + Comida = 6.25");
        verificar(pedido.getProductos().get(0).descripcion().contains("Bebida"), "Bebida se describe como Bebida");
        verificar(pedido.getProductos().get(1).descripcion().contains("vegetariana"), "Comida se describe con su dato propio");

        System.out.println(fallos == 0 ? "\nTodas las pruebas pasaron." : "\nFallaron " + fallos + " pruebas.");
        System.exit(fallos == 0 ? 0 : 1);
    }
}
