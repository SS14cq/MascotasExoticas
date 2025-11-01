package udistrital.avanzada.duelomagicos.modelo;
import java.io.*;
import java.util.*;
import udistrital.avanzada.duelomagicos.modelo.Hechizo;
import udistrital.avanzada.duelomagicos.modelo.Mago;

public class ConexionPropiedades {
    
    public static List<Mago> leerMagos(String rutaArchivo) throws IOException {
        List<Mago> magos = new ArrayList<>();
        Properties props = new Properties();
        File archivo = new File(rutaArchivo);
        String basePath = archivo.getParent();
        
        try (InputStream in = new FileInputStream(archivo)) {
            props.load(in);
            int count = Integer.parseInt(props.getProperty("count", "0"));
            
            for (int i = 1; i <= count; i++) {
                String nombre = props.getProperty("mago" + i + ".nombre");
                String casa = props.getProperty("mago" + i + ".casa");
                String imagenRelativa = props.getProperty("mago" + i + ".imagen");
                
                if (nombre != null && casa != null && imagenRelativa != null) {
                    // ✅ Construir ruta absoluta de la imagen
                    String rutaImagen = new File(basePath, imagenRelativa).getAbsolutePath();
                    magos.add(new Mago(nombre, casa, rutaImagen)); // ✅ Sin puntos iniciales
                }
            }
        }
        return magos;
    }
    
    public static List<Hechizo> leerHechizos(String rutaArchivo) throws IOException {
        List<Hechizo> hechizos = new ArrayList<>();
        Properties props = new Properties();
        
        try (InputStream in = new FileInputStream(rutaArchivo)) {
            props.load(in);
            int count = Integer.parseInt(props.getProperty("count", "0"));
            
            for (int i = 1; i <= count; i++) {
                String nombre = props.getProperty("hechizo" + i + ".nombre");
                String puntosStr = props.getProperty("hechizo" + i + ".puntos");
                
                if (nombre != null && puntosStr != null) {
                    int puntos = Integer.parseInt(puntosStr);
                    hechizos.add(new Hechizo(nombre, puntos));
                }
            }
        }
        return hechizos;
    }
}