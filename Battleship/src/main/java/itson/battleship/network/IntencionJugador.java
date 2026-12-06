package itson.battleship.network;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class IntencionJugador {

    public static final String DISPARO = "DISPARO";
    public static final String LISTO = "LISTO";
    public static final String UNIRSE = "UNIRSE";
    public static final String CONFIRMAR_TABLERO = "CONFIRMAR_TABLERO";
    public static final String PERFIL = "PERFIL";
    public static final String ABANDONAR = "ABANDONAR";

    private String accion;
    private String jugador;
    private String codigo;
    private int x;
    private int y;
    private List<NaveColocada> naves;

    public IntencionJugador(String accion, String jugador, String codigo, int x, int y) {
        this(accion, jugador, codigo, x, y, new ArrayList<NaveColocada>());
    }

    public IntencionJugador(String accion, String jugador, String codigo, int x, int y, List<NaveColocada> naves) {
        this.accion = accion;
        this.jugador = jugador;
        this.codigo = codigo;
        this.x = x;
        this.y = y;
        this.naves = naves;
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

    public static IntencionJugador confirmarTablero(String jugador, List<NaveColocada> naves) {
        return new IntencionJugador(CONFIRMAR_TABLERO, jugador, "", -1, -1, naves);
    }

    public static IntencionJugador perfil(String nombre) {
        return new IntencionJugador(PERFIL, nombre, "", -1, -1);
    }

    public static IntencionJugador abandonar(String jugador) {
        return new IntencionJugador(ABANDONAR, jugador, "", -1, -1);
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

    public List<NaveColocada> getNaves() {
        return naves;
    }

    public String aContenido() {
        Map<String, String> campos = new LinkedHashMap<>();
        campos.put("accion", accion);
        campos.put("jugador", jugador);
        campos.put("codigo", codigo);
        campos.put("x", String.valueOf(x));
        campos.put("y", String.valueOf(y));
        campos.put("naves", NaveColocada.aTexto(naves));
        return Campos.codificar(campos);
    }

    public static IntencionJugador desdeContenido(String contenido) {
        Map<String, String> campos = Campos.decodificar(contenido);
        return new IntencionJugador(campos.get("accion"), campos.get("jugador"), campos.get("codigo"),
                Integer.parseInt(campos.get("x")), Integer.parseInt(campos.get("y")),
                NaveColocada.desdeTexto(campos.get("naves")));
    }
}
