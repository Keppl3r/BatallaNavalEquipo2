package itson.battleship.network;

import itson.battleship.enums.EstadoPartida;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class DatosPartida {

    private EstadoPartida estadoPartida;
    private String codigo;
    private boolean codigoInvalido;
    private boolean partidaLlena;
    private List<String> jugadores;

    public DatosPartida(EstadoPartida estadoPartida, String codigo, boolean codigoInvalido, boolean partidaLlena, List<String> jugadores) {
        this.estadoPartida = estadoPartida;
        this.codigo = codigo;
        this.codigoInvalido = codigoInvalido;
        this.partidaLlena = partidaLlena;
        this.jugadores = jugadores;
    }

    public EstadoPartida getEstadoPartida() {
        return estadoPartida;
    }

    public String getCodigo() {
        return codigo;
    }

    public boolean isCodigoInvalido() {
        return codigoInvalido;
    }

    public boolean isPartidaLlena() {
        return partidaLlena;
    }

    public List<String> getJugadores() {
        return jugadores;
    }

    public String aContenido() {
        Map<String, String> campos = new LinkedHashMap<>();
        campos.put("estadoPartida", estadoPartida.name());
        campos.put("codigo", codigo);
        campos.put("codigoInvalido", String.valueOf(codigoInvalido));
        campos.put("partidaLlena", String.valueOf(partidaLlena));
        campos.put("jugadores", String.join(",", jugadores));
        return Campos.codificar(campos);
    }

    public static DatosPartida desdeContenido(String contenido) {
        Map<String, String> campos = Campos.decodificar(contenido);
        List<String> jugadores = new ArrayList<>();
        String nombres = campos.get("jugadores");
        if (nombres != null && !nombres.isEmpty()) {
            for (String nombre : nombres.split(",")) {
                jugadores.add(nombre);
            }
        }
        return new DatosPartida(
                EstadoPartida.valueOf(campos.get("estadoPartida")),
                campos.get("codigo"),
                Boolean.parseBoolean(campos.get("codigoInvalido")),
                Boolean.parseBoolean(campos.get("partidaLlena")),
                jugadores);
    }
}
