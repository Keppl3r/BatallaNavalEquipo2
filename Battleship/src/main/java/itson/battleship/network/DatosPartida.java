package itson.battleship.network;

import itson.battleship.enums.EstadoPartida;
import itson.battleship.model.IModel;
import itson.battleship.model.Jugador;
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
    private List<String> jugadores;
    private List<String> listos;

    public DatosPartida(EstadoPartida estadoPartida, String codigo, List<String> jugadores, List<String> listos) {
        this.estadoPartida = estadoPartida;
        this.codigo = codigo;
        this.jugadores = jugadores;
        this.listos = listos;
    }

    public EstadoPartida getEstadoPartida() {
        return estadoPartida;
    }

    public String getCodigo() {
        return codigo;
    }

    public List<String> getJugadores() {
        return jugadores;
    }

    public List<String> getListos() {
        return listos;
    }

    public static DatosPartida desdeModelo(IModel modelo) {
        List<String> nombres = new ArrayList<>();
        List<String> listos = new ArrayList<>();
        for (Jugador jugador : modelo.obtenerJugadores()) {
            nombres.add(jugador.getNombre());
            if (jugador.estaListo()) {
                listos.add(jugador.getNombre());
            }
        }
        return new DatosPartida(modelo.obtenerEstadoPartida(), modelo.obtenerCodigo(), nombres, listos);
    }

    public String aContenido() {
        Map<String, String> campos = new LinkedHashMap<>();
        campos.put("estadoPartida", estadoPartida.name());
        campos.put("codigo", codigo);
        campos.put("jugadores", String.join(",", jugadores));
        campos.put("listos", String.join(",", listos));
        return Campos.codificar(campos);
    }

    public static DatosPartida desdeContenido(String contenido) {
        Map<String, String> campos = Campos.decodificar(contenido);
        return new DatosPartida(
                EstadoPartida.valueOf(campos.get("estadoPartida")),
                campos.get("codigo"),
                separar(campos.get("jugadores")),
                separar(campos.get("listos")));
    }

    private static List<String> separar(String texto) {
        List<String> lista = new ArrayList<>();
        if (texto != null && !texto.isEmpty()) {
            for (String valor : texto.split(",")) {
                lista.add(valor);
            }
        }
        return lista;
    }
}
