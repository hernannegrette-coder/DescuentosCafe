package vista;

import controlador.ControladorDescuentos;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * Vista: solo dibuja la interfaz y reenvía los eventos al controlador.
 *
 * Jerarquía de la GUI (como en la unidad 3):
 *   JFrame (nivel superior) -> JPanel (intermedio) -> JLabel, JTextField, JButton, JTextArea (atómicos)
 */
public class VentanaDescuentos extends JFrame {

    private final ControladorDescuentos controlador;

    private final JTextField campoMonto = new JTextField(10);
    private final JButton botonCalcular = new JButton("Calcular Descuento");
    private final JTextArea areaResultado = new JTextArea(12, 48);

    public VentanaDescuentos(ControladorDescuentos controlador) {
        super("Calculadora de descuentos - Cafetería");
        this.controlador = controlador;
        construirInterfaz();
        configurarEventos();
    }

    private void construirInterfaz() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Panel superior: etiqueta + campo de monto + botón (FlowLayout)
        JPanel panelEntrada = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelEntrada.add(new JLabel("Monto total ($):"));
        panelEntrada.add(campoMonto);
        panelEntrada.add(botonCalcular);

        areaResultado.setEditable(false);
        areaResultado.setLineWrap(true);
        areaResultado.setWrapStyleWord(true);

        // Panel principal con BorderLayout: entrada al norte, resultados al centro
        JPanel panelPrincipal = new JPanel(new BorderLayout(8, 8));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelPrincipal.add(panelEntrada, BorderLayout.NORTH);
        panelPrincipal.add(new JScrollPane(areaResultado), BorderLayout.CENTER);

        setContentPane(panelPrincipal);
        pack();
        setLocationRelativeTo(null);
        // Al iniciar, se intenta la conexión y se muestra el resultado en el JTextArea
        areaResultado.append(controlador.verificarConexion() + "\n");
        areaResultado.append("Escribe el monto de la compra y presiona \"Calcular Descuento\".\n");
    }

    private void configurarEventos() {
        // El botón y la tecla Enter en el campo de texto hacen lo mismo
        botonCalcular.addActionListener(e -> alCalcular());
        campoMonto.addActionListener(e -> alCalcular());
    }

    /** 1. Obtener el monto  2. Aplicar la lógica (en el controlador)  3. Mostrar el resultado. */
    private void alCalcular() {
        String texto = campoMonto.getText();
        String mensaje = controlador.calcular(texto);
        areaResultado.append(mensaje + "\n");
        campoMonto.selectAll();
        campoMonto.requestFocusInWindow();
    }
}
