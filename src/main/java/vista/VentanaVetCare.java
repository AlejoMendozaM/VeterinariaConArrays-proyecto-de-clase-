package vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Font;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * Ventana del sistema. ENTREGADA POR EL DOCENTE: no necesita modificarla.
 * Solo captura datos (getters) y muestra resultados (mostrar).
 */
public class VentanaVetCare extends JFrame {

    private JButton btnCrear;
    private JButton btnVerEstado;
    private JTextField txtCodigoMascota;
    private JTextField txtNombre;
    private JTextField txtTipo;
    private JTextField txtPeso;
    private JTextField txtEspacio;
    private JButton btnRegistrar;
    private JTextField txtAfectado;
    private JButton btnReubicar;
    private JTextArea areaResultados;

    public VentanaVetCare() {
        setTitle("VETCARE - Control de hospitalizacion (ArrayList)");
        setSize(980, 640);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        btnCrear = new JButton("Crear espacios");
        btnCrear.setActionCommand("CREAR");
        btnVerEstado = new JButton("Ver estado");
        btnVerEstado.setActionCommand("VER_ESTADO");
        txtCodigoMascota = new JTextField();
        txtCodigoMascota.setName("txtCodigoMascota");
        txtNombre = new JTextField();
        txtNombre.setName("txtNombre");
        txtTipo = new JTextField();
        txtTipo.setName("txtTipo");
        txtPeso = new JTextField();
        txtPeso.setName("txtPeso");
        txtEspacio = new JTextField();
        txtEspacio.setName("txtEspacio");
        btnRegistrar = new JButton("Registrar ingreso");
        btnRegistrar.setActionCommand("REGISTRAR");
        txtAfectado = new JTextField();
        txtAfectado.setName("txtAfectado");
        btnReubicar = new JButton("Reubicar mascota");
        btnReubicar.setActionCommand("REUBICAR");
        areaResultados = new JTextArea();
        areaResultados.setEditable(false);
        areaResultados.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        JPanel columna = new JPanel();
        columna.setLayout(new BoxLayout(columna, BoxLayout.Y_AXIS));
        JPanel p1 = new JPanel(new GridLayout(1, 2, 5, 5));
        p1.setBorder(BorderFactory.createTitledBorder("RF1. Espacios de hospitalizacion"));
        p1.add(btnCrear);
        p1.add(btnVerEstado);
        columna.add(p1);
        JPanel p2 = new JPanel(new GridLayout(6, 2, 5, 5));
        p2.setBorder(BorderFactory.createTitledBorder("RF2. Registro de ingreso"));
        p2.add(new JLabel("Codigo mascota:"));
        p2.add(txtCodigoMascota);
        p2.add(new JLabel("Nombre:"));
        p2.add(txtNombre);
        p2.add(new JLabel("Tipo (Perro / Gato):"));
        p2.add(txtTipo);
        p2.add(new JLabel("Peso (kg):"));
        p2.add(txtPeso);
        p2.add(new JLabel("Codigo espacio:"));
        p2.add(txtEspacio);
        p2.add(new JLabel(""));
        p2.add(btnRegistrar);
        columna.add(p2);
        JPanel p3 = new JPanel(new GridLayout(2, 2, 5, 5));
        p3.setBorder(BorderFactory.createTitledBorder("RF3. Reubicacion por mantenimiento"));
        p3.add(new JLabel("Espacio afectado:"));
        p3.add(txtAfectado);
        p3.add(new JLabel(""));
        p3.add(btnReubicar);
        columna.add(p3);

        JPanel izquierda = new JPanel(new BorderLayout());
        izquierda.add(columna, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(areaResultados);
        scroll.setBorder(BorderFactory.createTitledBorder("Resultados"));

        setLayout(new BorderLayout(8, 8));
        add(izquierda, BorderLayout.WEST);
        add(scroll, BorderLayout.CENTER);
    }

    public void agregarOyente(ActionListener oyente) {
        btnCrear.addActionListener(oyente);
        btnVerEstado.addActionListener(oyente);
        btnRegistrar.addActionListener(oyente);
        btnReubicar.addActionListener(oyente);
    }

    public String getCodigoMascota() {
        return txtCodigoMascota.getText().trim();
    }
    public String getNombre() {
        return txtNombre.getText().trim();
    }
    public String getTipo() {
        return txtTipo.getText().trim();
    }
    public String getPeso() {
        return txtPeso.getText().trim();
    }
    public String getEspacio() {
        return txtEspacio.getText().trim();
    }
    public String getAfectado() {
        return txtAfectado.getText().trim();
    }

    public void mostrar(String texto) {
        areaResultados.append(texto + "\n\n");
        areaResultados.setCaretPosition(areaResultados.getDocument().getLength());
    }
}
