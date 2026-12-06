package itson.battleship.network;

/**
 * Unico objeto que viaja entre el Host y el Peer.
 * tipo = AccionJugador (Peer -> Host) o ResultadoYEstado (Host -> Peer).
 *
 * @author Luis Francisco Salido Varela - 187523
 */
public class Mensaje {

    public static final String ACCION_JUGADOR = "AccionJugador";
    public static final String RESULTADO_Y_ESTADO = "ResultadoYEstado";

    private String tipo;
    private String contenido;

    public Mensaje(String tipo, String contenido) {
        this.tipo = tipo;
        this.contenido = contenido;
    }

    public String getTipo() {
        return tipo;
    }

    public String getContenido() {
        return contenido;
    }
}
