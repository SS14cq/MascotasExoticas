package udistrital.avanzada.duelomagicos.control;

import java.util.List;
import javax.swing.SwingUtilities;
import udistrital.avanzada.duelomagicos.modelo.DueloMagico;
import udistrital.avanzada.duelomagicos.modelo.Hechizo;
import udistrital.avanzada.duelomagicos.modelo.Mago;
import udistrital.avanzada.duelomagicos.vista.VistaPrincipal;

/**
 * Controlador que gestiona la lógica del torneo de magos.
 * Coordina los duelos sucesivos hasta determinar un campeón.
 * Integra las animaciones de batalla visual.
 * 
 * @author Steban
 * @version 2.1
 */
public class ControladorTorneo {
    private final VistaPrincipal vista;
    private static final int PAUSA_ENTRE_DUELOS = 2000;
    private String nombreMago1Actual;
    private String nombreMago2Actual;

    /**
     * Constructor del controlador de torneo.
     * @param vista Vista principal de la aplicación
     */
    public ControladorTorneo(VistaPrincipal vista) {
        this.vista = vista;
    }

    /**
     * Ejecuta el torneo completo entre todos los magos.
     * @param magos Lista de magos participantes
     * @param hechizos Lista de hechizos disponibles
     * @return Mago ganador del torneo
     */
    public Mago ejecutarTorneo(List<Mago> magos, List<Hechizo> hechizos) {
        if (magos == null || magos.size() < 2 || hechizos == null || hechizos.isEmpty()) {
            return null;
        }

        Mago campeonActual = magos.get(0);

        for (int i = 1; i < magos.size(); i++) {
            Mago desafiante = magos.get(i);
            
            // ✅ Crear variables finales para usar en lambda
            final Mago mago1Final = campeonActual;
            final Mago mago2Final = desafiante;

            notificarInicioDuelo(mago1Final, mago2Final);
            
            // Configurar la batalla visual
            SwingUtilities.invokeLater(() -> 
                vista.configurarBatalla(mago1Final, mago2Final)
            );
            
            pausar(1000); // Pausa para que se vea la configuración

            Mago ganadorDuelo = ejecutarDuelo(campeonActual, desafiante, hechizos, magos);

            notificarFinDuelo(ganadorDuelo);

            campeonActual = ganadorDuelo;

            pausarEntreDuelos();
        }

        return campeonActual;
    }

    /**
     * Ejecuta un duelo individual entre dos magos.
     * @param mago1 Primer mago
     * @param mago2 Segundo mago
     * @param hechizos Lista de hechizos disponibles
     * @param todosMagos Lista completa de magos para actualizar vista
     * @return Mago ganador del duelo
     */
    private Mago ejecutarDuelo(Mago mago1, Mago mago2, List<Hechizo> hechizos, List<Mago> todosMagos) {
        DueloMagico duelo = new DueloMagico(mago1, mago2, hechizos);
        duelo.prepararDuelo();
        
        // Guardar los nombres para identificar quién lanza
        nombreMago1Actual = mago1.getNombre();
        nombreMago2Actual = mago2.getNombre();

        Runnable actualizadorVista = () -> {
            SwingUtilities.invokeLater(() -> {
                vista.actualizarEstadoMagos(todosMagos);
                vista.actualizarBatalla(mago1, mago2);
            });
        };

        DueloRunnable runnable1 = new DueloRunnable(
            mago1, mago2, duelo, true,
            (nombre, hechizo) -> {
                vista.mostrarAccion("🔮 " + nombre + " lanza " + hechizo + "!");
                vista.lanzarHechizoDesde(nombre, hechizo, true);
            },
            actualizadorVista
        );

        DueloRunnable runnable2 = new DueloRunnable(
            mago2, mago1, duelo, false,
            (nombre, hechizo) -> {
                vista.mostrarAccion("⚡ " + nombre + " lanza " + hechizo + "!");
                vista.lanzarHechizoDesde(nombre, hechizo, false);
            },
            actualizadorVista
        );

        Thread hilo1 = new Thread(runnable1);
        Thread hilo2 = new Thread(runnable2);

        duelo.getCampoDuelo().iniciarDuelo();
        hilo1.start();
        hilo2.start();

        esperarFinDuelo(duelo);

        duelo.getCampoDuelo().finalizarDuelo();

        try {
            hilo1.join(1000);
            hilo2.join(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return duelo.obtenerGanador();
    }

    /**
     * Espera activamente hasta que el duelo termine.
     * @param duelo Duelo a monitorear
     */
    private void esperarFinDuelo(DueloMagico duelo) {
        while (!duelo.dueloTerminado()) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Notifica a la vista el inicio de un duelo.
     * @param mago1 Primer participante
     * @param mago2 Segundo participante
     */
    private void notificarInicioDuelo(Mago mago1, Mago mago2) {
        SwingUtilities.invokeLater(() ->
            vista.mostrarAccion("⚔️ INICIA DUELO: " + mago1.getNombre() + " vs " + mago2.getNombre())
        );
    }

    /**
     * Notifica a la vista el fin de un duelo.
     * @param ganador Mago ganador del duelo
     */
    private void notificarFinDuelo(Mago ganador) {
        SwingUtilities.invokeLater(() ->
            vista.mostrarAccion("🏆 GANADOR DEL DUELO: " + ganador.getNombre() +
                " (" + ganador.getCasa() + ") - " + ganador.getPuntos() + " puntos")
        );
    }

    /**
     * Pausa la ejecución entre duelos.
     */
    private void pausarEntreDuelos() {
        pausar(PAUSA_ENTRE_DUELOS);
    }
    
    /**
     * Pausa la ejecución por un tiempo específico.
     */
    private void pausar(int milisegundos) {
        try {
            Thread.sleep(milisegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}