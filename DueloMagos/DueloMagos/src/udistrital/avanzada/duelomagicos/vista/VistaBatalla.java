package udistrital.avanzada.duelomagicos.vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import udistrital.avanzada.duelomagicos.modelo.Mago;

/**
 * Vista de batalla que muestra el duelo entre dos magos con animaciones.
 * Los hechizos se lanzan desde las imágenes de los magos.
 * 
 * @author Steban
 * @version 2.0
 */
public class VistaBatalla extends JPanel {
    
    private static final int PANEL_WIDTH = 800;
    private static final int PANEL_HEIGHT = 400;
    private static final int MAGO_SIZE = 120;
    private static final int MAGO_Y = 140;
    
    // Posiciones de los magos
    private static final int MAGO1_X = 50;
    private static final int MAGO2_X = 580;
    
    private JLabel lblMago1;
    private JLabel lblMago2;
    private JLabel lblNombreMago1;
    private JLabel lblNombreMago2;
    private JProgressBar barraMago1;
    private JProgressBar barraMago2;
    private JLabel lblHechizosMago1;
    private JLabel lblHechizosMago2;
    
    private List<HechizoVolador> hechizosVoladores;
    private Timer timerAnimacion;
    private Random random;
    
    // Colores y efectos
    private static final Color COLOR_FONDO = new Color(20, 20, 40);
    private static final Color COLOR_BARRA_VIDA = new Color(50, 200, 50);
    private static final Color COLOR_BARRA_FONDO = new Color(100, 100, 100);
    
    /**
     * Constructor de la vista de batalla
     */
    public VistaBatalla() {
        setLayout(null);
        setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        setBackground(COLOR_FONDO);
        
        hechizosVoladores = new ArrayList<>();
        random = new Random();
        
        inicializarComponentes();
        iniciarAnimacion();
    }
    
    /**
     * Inicializa todos los componentes visuales
     */
    private void inicializarComponentes() {
        // Mago 1 (izquierda)
        lblMago1 = new JLabel();
        lblMago1.setBounds(MAGO1_X, MAGO_Y, MAGO_SIZE, MAGO_SIZE);
        add(lblMago1);
        
        lblNombreMago1 = new JLabel("", SwingConstants.CENTER);
        lblNombreMago1.setBounds(MAGO1_X - 30, MAGO_Y - 40, MAGO_SIZE + 60, 25);
        lblNombreMago1.setFont(new Font("Serif", Font.BOLD, 16));
        lblNombreMago1.setForeground(Color.CYAN);
        add(lblNombreMago1);
        
        barraMago1 = new JProgressBar(0, 250);
        barraMago1.setBounds(MAGO1_X - 30, MAGO_Y + MAGO_SIZE + 10, MAGO_SIZE + 60, 20);
        barraMago1.setStringPainted(true);
        barraMago1.setForeground(COLOR_BARRA_VIDA);
        barraMago1.setBackground(COLOR_BARRA_FONDO);
        add(barraMago1);
        
        lblHechizosMago1 = new JLabel("Hechizos: 0", SwingConstants.CENTER);
        lblHechizosMago1.setBounds(MAGO1_X - 30, MAGO_Y + MAGO_SIZE + 35, MAGO_SIZE + 60, 20);
        lblHechizosMago1.setFont(new Font("Arial", Font.PLAIN, 12));
        lblHechizosMago1.setForeground(Color.WHITE);
        add(lblHechizosMago1);
        
        // Mago 2 (derecha)
        lblMago2 = new JLabel();
        lblMago2.setBounds(MAGO2_X, MAGO_Y, MAGO_SIZE, MAGO_SIZE);
        add(lblMago2);
        
        lblNombreMago2 = new JLabel("", SwingConstants.CENTER);
        lblNombreMago2.setBounds(MAGO2_X - 30, MAGO_Y - 40, MAGO_SIZE + 60, 25);
        lblNombreMago2.setFont(new Font("Serif", Font.BOLD, 16));
        lblNombreMago2.setForeground(Color.ORANGE);
        add(lblNombreMago2);
        
        barraMago2 = new JProgressBar(0, 250);
        barraMago2.setBounds(MAGO2_X - 30, MAGO_Y + MAGO_SIZE + 10, MAGO_SIZE + 60, 20);
        barraMago2.setStringPainted(true);
        barraMago2.setForeground(COLOR_BARRA_VIDA);
        barraMago2.setBackground(COLOR_BARRA_FONDO);
        add(barraMago2);
        
        lblHechizosMago2 = new JLabel("Hechizos: 0", SwingConstants.CENTER);
        lblHechizosMago2.setBounds(MAGO2_X - 30, MAGO_Y + MAGO_SIZE + 35, MAGO_SIZE + 60, 20);
        lblHechizosMago2.setFont(new Font("Arial", Font.PLAIN, 12));
        lblHechizosMago2.setForeground(Color.WHITE);
        add(lblHechizosMago2);
    }
    
    /**
     * Configura los magos en la vista de batalla
     */
    public void configurarMagos(Mago mago1, Mago mago2) {
        // Cargar imágenes
        cargarImagenMago(lblMago1, mago1.getRutaImagen());
        cargarImagenMago(lblMago2, mago2.getRutaImagen());
        
        // Configurar nombres
        lblNombreMago1.setText(mago1.getNombre());
        lblNombreMago2.setText(mago2.getNombre());
        
        // Resetear barras
        barraMago1.setValue(0);
        barraMago2.setValue(0);
        lblHechizosMago1.setText("Hechizos: 0");
        lblHechizosMago2.setText("Hechizos: 0");
    }
    
    /**
     * Carga la imagen de un mago
     */
    private void cargarImagenMago(JLabel label, String rutaImagen) {
        try {
            ImageIcon icono = new ImageIcon(rutaImagen);
            Image imagenEscalada = icono.getImage().getScaledInstance(
                MAGO_SIZE, MAGO_SIZE, Image.SCALE_SMOOTH
            );
            label.setIcon(new ImageIcon(imagenEscalada));
        } catch (Exception e) {
            label.setText("?");
            label.setForeground(Color.RED);
            label.setFont(new Font("Arial", Font.BOLD, 48));
            label.setHorizontalAlignment(SwingConstants.CENTER);
        }
    }
    
    /**
     * Actualiza el estado de los magos
     */
    public void actualizarEstado(Mago mago1, Mago mago2) {
        SwingUtilities.invokeLater(() -> {
            barraMago1.setValue(mago1.getPuntos());
            barraMago1.setString(mago1.getPuntos() + " / 250");
            lblHechizosMago1.setText("Hechizos: " + mago1.getCantidadHechizos());
            
            barraMago2.setValue(mago2.getPuntos());
            barraMago2.setString(mago2.getPuntos() + " / 250");
            lblHechizosMago2.setText("Hechizos: " + mago2.getCantidadHechizos());
        });
    }
    
    /**
     * Lanza un hechizo desde un mago hacia el otro
     */
    public void lanzarHechizo(String nombreMago, String nombreHechizo, boolean esMago1) {
        SwingUtilities.invokeLater(() -> {
            int origenX = esMago1 ? MAGO1_X + MAGO_SIZE : MAGO2_X;
            int destinoX = esMago1 ? MAGO2_X : MAGO1_X + MAGO_SIZE;
            int y = MAGO_Y + MAGO_SIZE / 2;
            
            Color colorHechizo = generarColorAleatorio();
            HechizoVolador hechizo = new HechizoVolador(
                nombreHechizo, origenX, y, destinoX, colorHechizo
            );
            
            synchronized (hechizosVoladores) {
                hechizosVoladores.add(hechizo);
            }
        });
    }
    
    /**
     * Genera un color aleatorio para los hechizos
     */
    private Color generarColorAleatorio() {
        Color[] colores = {
            new Color(255, 100, 255), // Rosa mágico
            new Color(100, 255, 255), // Cyan
            new Color(255, 255, 100), // Amarillo
            new Color(100, 255, 100), // Verde
            new Color(255, 150, 100), // Naranja
            new Color(200, 100, 255)  // Púrpura
        };
        return colores[random.nextInt(colores.length)];
    }
    
    /**
     * Inicia el timer de animación
     */
    private void iniciarAnimacion() {
        timerAnimacion = new Timer(30, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarHechizos();
                repaint();
            }
        });
        timerAnimacion.start();
    }
    
    /**
     * Actualiza la posición de todos los hechizos voladores
     */
    private void actualizarHechizos() {
        synchronized (hechizosVoladores) {
            List<HechizoVolador> hechizosAEliminar = new ArrayList<>();
            
            for (HechizoVolador hechizo : hechizosVoladores) {
                hechizo.actualizar();
                if (hechizo.haLlegado()) {
                    hechizosAEliminar.add(hechizo);
                }
            }
            
            hechizosVoladores.removeAll(hechizosAEliminar);
        }
    }
    
    /**
     * Dibuja el fondo y los hechizos
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Dibujar estrellas de fondo
        dibujarEstrellas(g2d);
        
        // Dibujar hechizos voladores
        synchronized (hechizosVoladores) {
            for (HechizoVolador hechizo : hechizosVoladores) {
                hechizo.dibujar(g2d);
            }
        }
    }
    
    /**
     * Dibuja estrellas decorativas en el fondo
     */
    private void dibujarEstrellas(Graphics2D g2d) {
        g2d.setColor(new Color(100, 100, 150, 100));
        for (int i = 0; i < 30; i++) {
            int x = (i * 73) % PANEL_WIDTH;
            int y = (i * 41) % PANEL_HEIGHT;
            int size = 2 + (i % 3);
            g2d.fillOval(x, y, size, size);
        }
    }
    
    /**
     * Detiene la animación
     */
    public void detenerAnimacion() {
        if (timerAnimacion != null) {
            timerAnimacion.stop();
        }
    }
    
    /**
     * Clase interna que representa un hechizo volando por el aire
     */
    private class HechizoVolador {
        private String nombre;
        private int x, y;
        private int destinoX;
        private Color color;
        private int velocidad = 12;
        private int tamano = 25;
        private boolean haciaDerecha;
        
        public HechizoVolador(String nombre, int x, int y, int destinoX, Color color) {
            this.nombre = nombre;
            this.x = x;
            this.y = y;
            this.destinoX = destinoX;
            this.color = color;
            this.haciaDerecha = destinoX > x;
        }
        
        public void actualizar() {
            if (haciaDerecha) {
                x += velocidad;
            } else {
                x -= velocidad;
            }
        }
        
        public boolean haLlegado() {
            if (haciaDerecha) {
                return x >= destinoX;
            } else {
                return x <= destinoX;
            }
        }
        
        public void dibujar(Graphics2D g2d) {
            // Efecto de brillo
            int glowSize = tamano + 10;
            Color glowColor = new Color(
                color.getRed(), color.getGreen(), color.getBlue(), 50
            );
            g2d.setColor(glowColor);
            g2d.fillOval(x - glowSize/2, y - glowSize/2, glowSize, glowSize);
            
            // Hechizo principal
            g2d.setColor(color);
            g2d.fillOval(x - tamano/2, y - tamano/2, tamano, tamano);
            
            // Borde brillante
            g2d.setColor(Color.WHITE);
            g2d.setStroke(new BasicStroke(2));
            g2d.drawOval(x - tamano/2, y - tamano/2, tamano, tamano);
            
            // Nombre del hechizo
            g2d.setFont(new Font("Serif", Font.BOLD, 12));
            FontMetrics fm = g2d.getFontMetrics();
            int textWidth = fm.stringWidth(nombre);
            g2d.drawString(nombre, x - textWidth/2, y - tamano);
        }
    }
}