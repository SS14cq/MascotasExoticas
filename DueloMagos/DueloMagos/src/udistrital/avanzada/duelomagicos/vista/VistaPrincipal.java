package udistrital.avanzada.duelomagicos.vista;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;
import udistrital.avanzada.duelomagicos.modelo.Hechizo;
import udistrital.avanzada.duelomagicos.modelo.Mago;

/**
 * Vista principal de la aplicación del Torneo de Magos.
 * Incluye controles y una arena de batalla visual.
 * 
 * @author Steban
 * @version 3.0
 */
public class VistaPrincipal extends JFrame {

    private final Map<String, PanelEstadoMago> panelesMagos = new HashMap<>();
    private final JPanel panelMagos = new JPanel();
    private final JPanel panelHechizos = new JPanel();
    private final JLabel lblAccion = new JLabel("⏳ Esperando acción...");
    private final JButton btnCargarMagos = new JButton("📚 Cargar Magos");
    private final JButton btnCargarHechizos = new JButton("✨ Cargar Hechizos");
    private final JButton btnIniciarDuelo = new JButton("⚔️ Iniciar Torneo");
    
    private VistaBatalla vistaBatalla;
    private JScrollPane scrollMagos;
    private JScrollPane scrollHechizos;

    // Colores personalizados
    private static final Color COLOR_FONDO_OSCURO = new Color(45, 35, 65);
    private static final Color COLOR_BOTON_AZUL = new Color(70, 130, 180);
    private static final Color COLOR_BOTON_NARANJA = new Color(255, 140, 0);
    private static final Color COLOR_PANEL_OSCURO = new Color(40, 40, 60);
    private static final Color COLOR_TEXTO_ACCION = new Color(60, 60, 100);

    /**
     * Constructor de la vista principal.
     */
    public VistaPrincipal() {
        setTitle("🔮 Torneo de los Tres Magos - Duelo Mágico ⚡");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 750);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        setResizable(false);

        configurarComponentes();
        construirInterfaz();
    }

    /**
     * Configura estilos y propiedades de los componentes principales.
     */
    private void configurarComponentes() {
        configurarBoton(btnCargarMagos, COLOR_BOTON_AZUL);
        configurarBoton(btnCargarHechizos, COLOR_BOTON_AZUL);
        configurarBoton(btnIniciarDuelo, COLOR_BOTON_NARANJA);

        panelMagos.setLayout(new BoxLayout(panelMagos, BoxLayout.Y_AXIS));
        panelMagos.setBackground(COLOR_PANEL_OSCURO);
        panelMagos.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.ORANGE, 2),
            "🧙 Magos Participantes",
            0, 0,
            new Font("Serif", Font.BOLD, 14),
            Color.ORANGE
        ));

        panelHechizos.setLayout(new BoxLayout(panelHechizos, BoxLayout.Y_AXIS));
        panelHechizos.setBackground(COLOR_PANEL_OSCURO);
        panelHechizos.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.MAGENTA, 2),
            "✨ Hechizos Disponibles",
            0, 0,
            new Font("Serif", Font.BOLD, 14),
            Color.MAGENTA
        ));

        lblAccion.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblAccion.setOpaque(true);
        lblAccion.setBackground(COLOR_TEXTO_ACCION);
        lblAccion.setForeground(Color.WHITE);
        lblAccion.setPreferredSize(new Dimension(1080, 40));
        lblAccion.setHorizontalAlignment(SwingConstants.CENTER);
        lblAccion.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        vistaBatalla = new VistaBatalla();
    }

    /**
     * Configura el estilo visual de un botón.
     */
    private void configurarBoton(JButton boton, Color color) {
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("Arial", Font.BOLD, 14));
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    /**
     * Construye la estructura visual de la interfaz.
     */
    private void construirInterfaz() {
        // Panel superior con botones
        JPanel topPanel = new JPanel();
        topPanel.setBackground(COLOR_FONDO_OSCURO);
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        topPanel.add(btnCargarMagos);
        topPanel.add(Box.createHorizontalStrut(10));
        topPanel.add(btnCargarHechizos);
        topPanel.add(Box.createHorizontalStrut(10));
        topPanel.add(btnIniciarDuelo);
        add(topPanel, BorderLayout.NORTH);

        // Panel central con arena de batalla
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(COLOR_FONDO_OSCURO);
        centerPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.YELLOW, 2),
            "⚔️ ARENA DE BATALLA",
            0, 0,
            new Font("Serif", Font.BOLD, 18),
            Color.YELLOW
        ));
        centerPanel.add(vistaBatalla, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        // Panel lateral izquierdo con magos
        scrollMagos = new JScrollPane(panelMagos);
        scrollMagos.setPreferredSize(new Dimension(200, 0));
        scrollMagos.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollMagos, BorderLayout.WEST);

        // Panel lateral derecho con hechizos
        scrollHechizos = new JScrollPane(panelHechizos);
        scrollHechizos.setPreferredSize(new Dimension(200, 0));
        scrollHechizos.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollHechizos, BorderLayout.EAST);

        // Panel inferior con acciones
        add(lblAccion, BorderLayout.SOUTH);
    }

    /**
     * Muestra los magos en el panel lateral.
     */
    public void mostrarMagos(List<Mago> magos) {
        panelMagos.removeAll();
        panelesMagos.clear();

        for (Mago mago : magos) {
            PanelEstadoMago panel = new PanelEstadoMago(mago);
            panelesMagos.put(mago.getNombre(), panel);
            panelMagos.add(panel);
            panelMagos.add(Box.createVerticalStrut(10));
        }

        panelMagos.revalidate();
        panelMagos.repaint();
    }

    /**
     * Muestra la lista de hechizos disponibles.
     */
    public void mostrarHechizos(List<Hechizo> hechizos) {
        panelHechizos.removeAll();
        if (hechizos != null && !hechizos.isEmpty()) {
            for (Hechizo hechizo : hechizos) {
                JLabel label = new JLabel("⚡ " + hechizo.toString());
                label.setFont(new Font("Dialog", Font.ITALIC, 12));
                label.setForeground(Color.MAGENTA.brighter());
                label.setAlignmentX(Component.LEFT_ALIGNMENT);
                panelHechizos.add(label);
                panelHechizos.add(Box.createVerticalStrut(5));
            }
        }
        panelHechizos.revalidate();
        panelHechizos.repaint();
    }

    /**
     * Muestra un mensaje de acción en la parte inferior.
     */
    public void mostrarAccion(String texto) {
        lblAccion.setText(texto);
    }

    /**
     * Actualiza los paneles de estado de los magos.
     */
    public void actualizarEstadoMagos(List<Mago> magos) {
        for (Mago mago : magos) {
            PanelEstadoMago panel = panelesMagos.get(mago.getNombre());
            if (panel != null) {
                panel.actualizar(mago);
            }
        }
    }

    /**
     * Configura los magos que se enfrentarán en la arena de batalla.
     */
    public void configurarBatalla(Mago mago1, Mago mago2) {
        vistaBatalla.configurarMagos(mago1, mago2);
    }

    /**
     * Actualiza el estado visual de los magos en la arena.
     */
    public void actualizarBatalla(Mago mago1, Mago mago2) {
        vistaBatalla.actualizarEstado(mago1, mago2);
    }

    /**
     * Anima el lanzamiento de un hechizo en la arena de batalla.
     */
    public void animarHechizo(String nombreMago, String hechizo) {
        // Determinar si es mago 1 o mago 2 basado en el nombre
        // Asumimos que el primer mago configurado es mago1
        vistaBatalla.lanzarHechizo(nombreMago, hechizo, true); // Se ajustará en el controlador
    }

    /**
     * Lanza un hechizo desde un mago específico.
     */
    public void lanzarHechizoDesde(String nombreMago, String hechizo, boolean esMago1) {
        vistaBatalla.lanzarHechizo(nombreMago, hechizo, esMago1);
    }

    // Getters para los botones
    public JButton getBtnCargarMagos() {
        return btnCargarMagos;
    }

    public JButton getBtnCargarHechizos() {
        return btnCargarHechizos;
    }

    public JButton getBtnIniciarDuelo() {
        return btnIniciarDuelo;
    }
}