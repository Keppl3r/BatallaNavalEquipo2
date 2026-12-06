package itson.battleship.network;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class IntencionJugador {

    public static final String DISPARO = "DISPARO";
    public static final String LISTO = "LISTO";
    public static final String UNIRSE = "UNIRSE";

    private String accion;
    private String jugador;
    private String codigo;
    private int x;
    private int y;

    public IntencionJugador(String accion, String jugador, String codigo, int x, int y) {
        this.accion = accion;
        this.jugador = jugador;
        this.codigo = codigo;
        this.x = x;
        this.y = y;
    }

    public static IntencionJugador disparo(int x, int y) {
        return new IntencionJugador(DISPARO, "", "", x, y);
    }

    public static IntencionJugador listo(String jugador) {
        return new IntencionJugador(LISTO, jugador, "", -1, -1);
    }

    public static IntencionJugador unirse(String jugador, String codigo) {
        return new IntencionJugador(UNIRSE, jugador, codigo, -1, -1);
    }

    public String getAccion() {
        return accion;
    }

    public String getJugador() {
        return jugador;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public String aContenido() {
        Map<String, String> campos = new LinkedHashMap<>();
        campos.put("accion", accion);
        campos.put("jugador", jugador);
        campos.put("codigo", codigo);
        campos.put("x", String.valueOf(x));
        campos.put("y", String.valueOf(y));
        return Campos.codificar(campos);
    }

    public static IntencionJugador desdeContenido(String contenido) {
        Map<String, String> campos = Campos.decodificar(contenido);
        return new IntencionJugador(campos.get("accion"), campos.get("jugador"), campos.get("codigo"),
                Integer.parseInt(campos.get("x")), Integer.parseInt(campos.get("y")));
    }
}
