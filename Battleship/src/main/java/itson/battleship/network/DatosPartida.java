package itson.battleship.network;

import itson.battleship.enums.EstadoPartida;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Estado de la partida que el Host le manda al Peer despues de cada accion.
 * Version minima: solo lo que necesita el caso de uso Abandonar partida.
 *
 * @author Luis Francisco Salido Varela - 187523
 */
public class DatosPartida {

    private EstadoPartida estadoPartida;
    private String jugadorEnTurno;
    private String ganador;
    private boolean abandono;

    public DatosPartida(EstadoPartida estadoPartida, String jugadorEnTurno, String ganador, boolean abandono) {
        this.estadoPartida = estadoPartida;
        this.jugadorEnTurno = jugadorEnTurno;
        this.ganador = ganador;
        this.abandono = abandono;
    }

    public EstadoPartida getEstadoPartida() {
        return estadoPartida;
    }

    public String getJugadorEnTurno() {
        return jugadorEnTurno;
    }

    public String getGanador() {
        return ganador;
    }

    public boolean isAbandono() {
        return abandono;
    }

    public String aContenido() {
        Map<String, String> campos = new LinkedHashMap<>();
        campos.put("estadoPartida", estadoPartida.name());
        campos.put("jugadorEnTurno", jugadorEnTurno);
        campos.put("ganador", ganador);
        campos.put("abandono", String.valueOf(abandono));
        return Campos.codificar(campos);
    }

    public static DatosPartida desdeContenido(String contenido) {
        Map<String, String> campos = Campos.decodificar(contenido);
        String ganador = campos.get("ganador");
        if (ganador != null && ganador.isEmpty()) {
            ganador = null;
        }
        return new DatosPartida(
                EstadoPartida.valueOf(campos.get("estadoPartida")),
                campos.get("jugadorEnTurno"),
                ganador,
                Boolean.parseBoolean(campos.get("abandono")));
    }
}
