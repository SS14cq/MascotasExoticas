package udistrital.avanzada.duelomagicos.control;

import java.io.IOException;
import java.util.List;
import javax.swing.JOptionPane;
import udistrital.avanzada.duelomagicos.modelo.Mago;
import udistrital.avanzada.duelomagicos.modelo.ConexionPropiedades;
import udistrital.avanzada.duelomagicos.vista.VistaPrincipal;

/**
 * Controlador encargado de cargar y mostrar los magos desde archivo de propiedades.
 * Se conecta con la vista para mostrar los magos participantes.
 * 
 * @author Steban
 * @version 1.2
 */
public class ControladorMagos {
    private final VistaPrincipal vista;
    private List<Mago> magosCargados;

    public ControladorMagos(VistaPrincipal vista) {
        this.vista = vista;
        
    }

    

    
    public void cargarDesdeArchivo(String rutaArchivo) throws IOException {
    magosCargados = ConexionPropiedades.leerMagos(rutaArchivo); // ✅ Usa la ruta seleccionada
    vista.mostrarMagos(magosCargados);
}


    /**
     * Devuelve la lista de magos cargados desde el archivo.
     * @return Lista de magos
     */
    public List<Mago> getMagos() {
        return magosCargados;
    }
}