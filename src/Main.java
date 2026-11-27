import controlador.ControladorDescuentos;
import datos.GestorBD;
import javax.swing.SwingUtilities;
import logica.ReglaPorMonto;
import logica.ServicioDescuento;
import vista.VentanaDescuentos;

/** Punto de entrada: arma las piezas (modelo, controlador, vista) y abre la ventana. */
public class Main {

    public static void main(String[] args) {
        ServicioDescuento servicio = new ServicioDescuento();
        servicio.agregarRegla(ReglaPorMonto.reglaEstandar());

        ControladorDescuentos controlador = new ControladorDescuentos(servicio, GestorBD.local());

        // Swing debe crearse en el hilo de eventos
        SwingUtilities.invokeLater(() -> new VentanaDescuentos(controlador).setVisible(true));
    }
}
