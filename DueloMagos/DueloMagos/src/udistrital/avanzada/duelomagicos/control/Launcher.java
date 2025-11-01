package udistrital.avanzada.duelomagicos.control;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import udistrital.avanzada.duelomagicos.vista.VistaPrincipal;

public class Launcher {
    
    public static void main(String[] args) {
        configurarLookAndFeel();
        
        SwingUtilities.invokeLater(() -> {
            VistaPrincipal vista = new VistaPrincipal();
            ControladorPrincipal controlador = new ControladorPrincipal(vista); // ✅ CAMBIO AQUÍ
            vista.setVisible(true);
        });
    }
    
    private static void configurarLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Si falla, se usará el Look and Feel por defecto
        }
    }
}