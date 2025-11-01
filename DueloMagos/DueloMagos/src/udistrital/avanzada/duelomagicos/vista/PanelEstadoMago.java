package udistrital.avanzada.duelomagicos.vista;

import javax.swing.*;
import java.awt.*;
import udistrital.avanzada.duelomagicos.modelo.Mago;

/**
 * Panel visual compacto que muestra el estado de un mago durante el torneo.
 * Diseñado para caber en paneles laterales.
 * 
 * @author Steban
 * @version 2.0
 */
public class PanelEstadoMago extends JPanel {
    private final JLabel lblNombre;
    private final JLabel lblCasa;
    private final JLabel lblHechizos;
    private final JProgressBar barraPuntos;
    private final JLabel lblImagen;

    /**
     * Constructor que crea el panel visual para un mago.
     * @param mago Mago a representar
     */
    public PanelEstadoMago(Mago mago) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(new Color(50, 50, 70));
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.ORANGE, 2),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        setMaximumSize(new Dimension(180, 200));
        setPreferredSize(new Dimension(180, 200));

        // Imagen del mago
        lblImagen = new JLabel();
        lblImagen.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblImagen.setPreferredSize(new Dimension(50, 50));
        cargarImagen(mago.getRutaImagen());

        // Nombre del mago
        lblNombre = new JLabel(mago.getNombre());
        lblNombre.setFont(new Font("Serif", Font.BOLD, 13));
        lblNombre.setForeground(Color.ORANGE);
        lblNombre.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Casa del mago
        lblCasa = new JLabel(mago.getCasa());
        lblCasa.setFont(new Font("Serif", Font.PLAIN, 11));
        lblCasa.setForeground(Color.WHITE);
        lblCasa.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Barra de puntos
        barraPuntos = new JProgressBar(0, 250);
        barraPuntos.setStringPainted(true);
        barraPuntos.setFont(new Font("Arial", Font.PLAIN, 10));
        barraPuntos.setForeground(new Color(255, 140, 0));
        barraPuntos.setBackground(Color.DARK_GRAY);
        barraPuntos.setBorder(BorderFactory.createLineBorder(Color.ORANGE));
        barraPuntos.setAlignmentX(Component.CENTER_ALIGNMENT);
        barraPuntos.setMaximumSize(new Dimension(160, 18));

        // Hechizos lanzados
        lblHechizos = new JLabel();
        lblHechizos.setFont(new Font("Serif", Font.PLAIN, 11));
        lblHechizos.setForeground(Color.WHITE);
        lblHechizos.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Agregar componentes al panel
        add(lblImagen);
        add(Box.createVerticalStrut(5));
        add(lblNombre);
        add(lblCasa);
        add(Box.createVerticalStrut(8));
        add(barraPuntos);
        add(Box.createVerticalStrut(5));
        add(lblHechizos);

        // Inicializar estado
        actualizar(mago);
    }

    /**
     * Carga la imagen del mago desde la ruta especificada.
     * @param rutaImagen Ruta del archivo de imagen
     */
    private void cargarImagen(String rutaImagen) {
        try {
            ImageIcon icono = new ImageIcon(rutaImagen);
            Image imagenEscalada = icono.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
            lblImagen.setIcon(new ImageIcon(imagenEscalada));
        } catch (Exception e) {
            lblImagen.setText("🧙");
            lblImagen.setFont(new Font("Arial", Font.BOLD, 36));
            lblImagen.setForeground(Color.ORANGE);
        }
    }

    /**
     * Actualiza los puntos y hechizos del mago en el panel.
     * @param mago Mago actualizado
     */
    public void actualizar(Mago mago) {
        barraPuntos.setValue(mago.getPuntos());
        barraPuntos.setString(mago.getPuntos() + " pts");
        lblHechizos.setText("✨ " + mago.getCantidadHechizos() + " hechizos");
    }
}