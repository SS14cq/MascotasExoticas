package udistrital.avanzada.duelomagicos.modelo;

public class Mago {
    private final String nombre;
    private final String casa;
    private int puntos;
    private int cantidadHechizos;
    private boolean aturdido;
    private String rutaImagen;
    
    /**
     * Constructor de Mago
     * @param nombre Nombre del mago
     * @param casa Casa mágica a la que pertenece
     * @param rutaImagen Ruta de la imagen del mago
     */
    public Mago(String nombre, String casa, String rutaImagen) {
        this.nombre = nombre;
        this.casa = casa;
        this.rutaImagen = rutaImagen;
        this.puntos = 0;  // ✅ Los puntos siempre inician en 0
        this.cantidadHechizos = 0;
        this.aturdido = false;
    }
    
    public String getRutaImagen() {
        return rutaImagen;
    }
    
    // Getters
    public String getNombre() { return nombre; }
    public String getCasa() { return casa; }
    public synchronized int getPuntos() { return puntos; }
    public synchronized int getCantidadHechizos() { return cantidadHechizos; }
    public synchronized boolean isAturdido() { return aturdido; }
    
    public synchronized void sumarPuntos(int p) { 
        puntos += p; 
    }
    
    public synchronized void incrementarHechizos() { 
        cantidadHechizos++; 
    }
    
    public synchronized void setAturdido(boolean estado) {
        this.aturdido = estado;
    }
    
    public synchronized void resetPuntos() {
        this.puntos = 0;
    }
    
    public synchronized void resetCantidadHechizos() {
        this.cantidadHechizos = 0;
    }
    
    public synchronized void resetAturdido() {
        this.aturdido = false;
    }
}