package udistrital.avanzada.duelomagicos.control;

import java.io.IOException;
import java.util.List;
import javax.swing.JOptionPane;
import udistrital.avanzada.duelomagicos.modelo.Hechizo;
import udistrital.avanzada.duelomagicos.modelo.ConexionPropiedades;
import udistrital.avanzada.duelomagicos.vista.VistaPrincipal;

/**
 * Controlador encargado de cargar y mostrar los hechizos desde archivo de propiedades.
 * Se conecta con la vista para mostrar los hechizos disponibles en el torneo.
 * 
 * @author Steban
 * @version 1.1
 */
public class ControladorHechizos {
    private final VistaPrincipal vista;
    private List<Hechizo> hechizosCargados;

    /**
     * Constructor del controlador de hechizos.
     * @param vista Vista principal de la aplicación
     */
    public ControladorHechizos(VistaPrincipal vista) {
        this.vista = vista;
        configurarEventos();
    }

    /**
     * Configura los eventos del botón de cargar hechizos.
     */
    private void configurarEventos() {
        vista.getBtnCargarHechizos().addActionListener(e -> cargarHechizos());
    }

    /**
     * Carga los hechizos desde el archivo .properties y los muestra en la vista.
     */
    private void cargarHechizos() {
        try {
            hechizosCargados = ConexionPropiedades.leerHechizos("hechizos.properties");
            vista.mostrarHechizos(hechizosCargados);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(vista, "Error al cargar hechizos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    public void cargarDesdeArchivo(String rutaArchivo) throws IOException {
    hechizosCargados = ConexionPropiedades.leerHechizos(rutaArchivo);
    vista.mostrarHechizos(hechizosCargados);
}

    /**
     * Devuelve la lista de hechizos cargados desde el archivo.
     * @return Lista de hechizos
     */
    public List<Hechizo> getHechizos() {
        return hechizosCargados;
    }
}