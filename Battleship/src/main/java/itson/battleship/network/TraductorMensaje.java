package itson.battleship.network;

import itson.battleship.dto.ConteoNaves;
import itson.battleship.dto.DatosPartida;
import itson.battleship.dto.IntencionJugador;
import itson.battleship.dto.NaveColocada;
import itson.battleship.enums.EstadoNave;
import itson.battleship.enums.EstadoPartida;
import itson.battleship.enums.MarcaCasilla;
import itson.battleship.enums.OrientacionNave;
import itson.battleship.enums.ResultadoDisparo;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public final class TraductorMensaje {

    private static final int TAMANO_TABLERO = 10;

    private TraductorMensaje() {
    }

    public static String codificarIntencion(IntencionJugador intencion) {
        Map<String, String> campos = new LinkedHashMap<>();
        campos.put("accion", intencion.getAccion());
        campos.put("jugador", intencion.getJugador());
        campos.put("codigo", intencion.getCodigo());
        campos.put("x", String.valueOf(intencion.getX()));
        campos.put("y", String.valueOf(intencion.getY()));
        campos.put("naves", navesATexto(intencion.getNaves()));
        return Campos.codificar(campos);
    }

    public static IntencionJugador decodificarIntencion(String contenido) {
        Map<String, String> campos = Campos.decodificar(contenido);
        return new IntencionJugador(campos.get("accion"), campos.get("jugador"), campos.get("codigo"),
                Integer.parseInt(campos.get("x")), Integer.parseInt(campos.get("y")),
                textoANaves(campos.get("naves")));
    }

    public static String codificarDatos(DatosPartida datos) {
        Map<String, String> campos = new LinkedHashMap<>();
        campos.put("estadoPartida", datos.getEstadoPartida().name());
        campos.put("codigo", datos.getCodigo());
        campos.put("jugador1", datos.getJugador1());
        campos.put("jugador2", datos.getJugador2());
        campos.put("listos", String.join(",", datos.getListos()));
        campos.put("confirmados", String.join(",", datos.getConfirmados()));
        campos.put("jugadorEnTurno", datos.getJugadorEnTurno());
        campos.put("ganador", datos.getGanador());
        campos.put("abandono", datos.getAbandono());
        campos.put("tiempoRestante", String.valueOf(datos.getTiempoRestante()));
        campos.put("resultado", nombreDe(datos.getResultado()));
        campos.put("estadoNave", nombreDe(datos.getEstadoNave()));
        campos.put("tipoNave", textoDe(datos.getTipoNave()));
        if (datos.hayCoordenada()) {
            campos.put("x", String.valueOf(datos.getCoordenadaX()));
            campos.put("y", String.valueOf(datos.getCoordenadaY()));
        }
        campos.put("tirador", datos.getTirador());
        campos.put("posicionInvalida", String.valueOf(datos.isPosicionInvalida()));
        campos.put("tiempoAgotado", String.valueOf(datos.isTiempoAgotado()));
        campos.put("tablero1", tableroATexto(datos.getTablero1()));
        campos.put("tablero2", tableroATexto(datos.getTablero2()));
        campos.put("marcador1", marcadorATexto(datos.getMarcador1()));
        campos.put("marcador2", marcadorATexto(datos.getMarcador2()));
        campos.put("codigoInvalido", String.valueOf(datos.isCodigoInvalido()));
        campos.put("partidaLlena", String.valueOf(datos.isPartidaLlena()));
        return Campos.codificar(campos);
    }

    public static DatosPartida decodificarDatos(String contenido) {
        Map<String, String> campos = Campos.decodificar(contenido);
        ResultadoDisparo resultado = null;
        if (!campos.get("resultado").isEmpty()) {
            resultado = ResultadoDisparo.valueOf(campos.get("resultado"));
        }
        EstadoNave estadoNave = null;
        if (!campos.get("estadoNave").isEmpty()) {
            estadoNave = EstadoNave.valueOf(campos.get("estadoNave"));
        }
        String tipoNave = null;
        if (!campos.get("tipoNave").isEmpty()) {
            tipoNave = campos.get("tipoNave");
        }
        int coordenadaX = -1;
        int coordenadaY = -1;
        if (campos.containsKey("x")) {
            coordenadaX = Integer.parseInt(campos.get("x"));
            coordenadaY = Integer.parseInt(campos.get("y"));
        }
        return new DatosPartida(
                EstadoPartida.valueOf(campos.get("estadoPartida")),
                campos.get("codigo"),
                campos.get("jugador1"),
                campos.get("jugador2"),
                separar(campos.get("listos")),
                separar(campos.get("confirmados")),
                campos.get("jugadorEnTurno"),
                campos.get("ganador"),
                campos.get("abandono"),
                Integer.parseInt(campos.get("tiempoRestante")),
                resultado,
                estadoNave,
                tipoNave,
                coordenadaX,
                coordenadaY,
                campos.get("tirador"),
                Boolean.parseBoolean(campos.get("posicionInvalida")),
                Boolean.parseBoolean(campos.get("tiempoAgotado")),
                textoATablero(campos.get("tablero1")),
                textoATablero(campos.get("tablero2")),
                textoAMarcador(campos.get("marcador1")),
                textoAMarcador(campos.get("marcador2")),
                Boolean.parseBoolean(campos.get("codigoInvalido")),
                Boolean.parseBoolean(campos.get("partidaLlena")));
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

    private static String nombreDe(Enum<?> valor) {
        if (valor == null) {
            return "";
        }
        return valor.name();
    }

    private static String textoDe(String valor) {
        if (valor == null) {
            return "";
        }
        return valor;
    }

    private static String tableroATexto(MarcaCasilla[][] tablero) {
        StringBuilder texto = new StringBuilder();
        for (int y = 0; y < TAMANO_TABLERO; y++) {
            for (int x = 0; x < TAMANO_TABLERO; x++) {
                if (texto.length() > 0) {
                    texto.append(",");
                }
                texto.append(tablero[y][x].name());
            }
        }
        return texto.toString();
    }

    private static MarcaCasilla[][] textoATablero(String texto) {
        String[] valores = texto.split(",");
        MarcaCasilla[][] tablero = new MarcaCasilla[TAMANO_TABLERO][TAMANO_TABLERO];
        for (int y = 0; y < TAMANO_TABLERO; y++) {
            for (int x = 0; x < TAMANO_TABLERO; x++) {
                tablero[y][x] = MarcaCasilla.valueOf(valores[y * TAMANO_TABLERO + x]);
            }
        }
        return tablero;
    }

    private static String marcadorATexto(List<ConteoNaves> marcador) {
        StringBuilder texto = new StringBuilder();
        for (ConteoNaves conteo : marcador) {
            if (texto.length() > 0) {
                texto.append("|");
            }
            texto.append(conteo.getTipo()).append(",").append(conteo.getTotal()).append(",")
                    .append(conteo.getSinDanos()).append(",").append(conteo.getAveriadas()).append(",")
                    .append(conteo.getHundidas());
        }
        return texto.toString();
    }

    private static List<ConteoNaves> textoAMarcador(String texto) {
        List<ConteoNaves> marcador = new ArrayList<>();
        if (texto == null || texto.isEmpty()) {
            return marcador;
        }
        for (String parte : texto.split("\\|")) {
            String[] valores = parte.split(",");
            marcador.add(new ConteoNaves(valores[0], Integer.parseInt(valores[1]), Integer.parseInt(valores[2]),
                    Integer.parseInt(valores[3]), Integer.parseInt(valores[4])));
        }
        return marcador;
    }

    private static String navesATexto(List<NaveColocada> naves) {
        StringBuilder texto = new StringBuilder();
        for (NaveColocada nave : naves) {
            if (texto.length() > 0) {
                texto.append("|");
            }
            texto.append(nave.getTipo()).append(",").append(nave.getOrientacion().name()).append(",")
                    .append(nave.getX()).append(",").append(nave.getY());
        }
        return texto.toString();
    }

    private static List<NaveColocada> textoANaves(String texto) {
        List<NaveColocada> naves = new ArrayList<>();
        if (texto == null || texto.isEmpty()) {
            return naves;
        }
        for (String parte : texto.split("\\|")) {
            String[] valores = parte.split(",");
            naves.add(new NaveColocada(valores[0], OrientacionNave.valueOf(valores[1]),
                    Integer.parseInt(valores[2]), Integer.parseInt(valores[3])));
        }
        return naves;
    }
}
