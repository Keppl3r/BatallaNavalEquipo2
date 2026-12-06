package itson.battleship.network;

import itson.battleship.enums.EstadoNave;
import itson.battleship.enums.EstadoPartida;
import itson.battleship.enums.MarcaCasilla;
import itson.battleship.enums.ResultadoDisparo;
import itson.battleship.model.ConteoNaves;
import itson.battleship.model.Coordenadas;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 *          Luis Francisco Salido Varela - 187523
 *          Jonatan Josue Castelo Peraza - 107624
 */
public class DatosPartida {

    private static final int TAMANO_TABLERO = 10;

    private EstadoPartida estadoPartida;
    private String codigo;
    private String jugador1;
    private String jugador2;
    private List<String> listos;
    private List<String> confirmados;
    private String jugadorEnTurno;
    private String ganador;
    private String abandono;
    private int tiempoRestante;
    private ResultadoDisparo resultado;
    private EstadoNave estadoNave;
    private String tipoNave;
    private Coordenadas coordenada;
    private String tirador;
    private boolean posicionInvalida;
    private boolean tiempoAgotado;
    private MarcaCasilla[][] tablero1;
    private MarcaCasilla[][] tablero2;
    private List<ConteoNaves> marcador1;
    private List<ConteoNaves> marcador2;
    private boolean codigoInvalido;
    private boolean partidaLlena;

    public DatosPartida(EstadoPartida estadoPartida, String codigo, String jugador1, String jugador2,
            List<String> listos, List<String> confirmados, String jugadorEnTurno, String ganador, String abandono,
            int tiempoRestante, ResultadoDisparo resultado, EstadoNave estadoNave,
            String tipoNave, Coordenadas coordenada, String tirador, boolean posicionInvalida,
            boolean tiempoAgotado, MarcaCasilla[][] tablero1, MarcaCasilla[][] tablero2,
            List<ConteoNaves> marcador1, List<ConteoNaves> marcador2, boolean codigoInvalido,
            boolean partidaLlena) {
        this.estadoPartida = estadoPartida;
        this.codigo = codigo;
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;
        this.listos = listos;
        this.confirmados = confirmados;
        this.jugadorEnTurno = jugadorEnTurno;
        this.ganador = ganador;
        this.abandono = abandono;
        this.tiempoRestante = tiempoRestante;
        this.resultado = resultado;
        this.estadoNave = estadoNave;
        this.tipoNave = tipoNave;
        this.coordenada = coordenada;
        this.tirador = tirador;
        this.posicionInvalida = posicionInvalida;
        this.tiempoAgotado = tiempoAgotado;
        this.tablero1 = tablero1;
        this.tablero2 = tablero2;
        this.marcador1 = marcador1;
        this.marcador2 = marcador2;
        this.codigoInvalido = codigoInvalido;
        this.partidaLlena = partidaLlena;
    }

    public EstadoPartida getEstadoPartida() {
        return estadoPartida;
    }

    public String getCodigo() {
        return codigo;
    }

    public List<String> getListos() {
        return listos;
    }

    public List<String> getConfirmados() {
        return confirmados;
    }

    public String getJugador1() {
        return jugador1;
    }

    public String getJugador2() {
        return jugador2;
    }

    public String getJugadorEnTurno() {
        return jugadorEnTurno;
    }

    public String getGanador() {
        return ganador;
    }

    public String getAbandono() {
        return abandono;
    }

    public int getTiempoRestante() {
        return tiempoRestante;
    }

    public ResultadoDisparo getResultado() {
        return resultado;
    }

    public EstadoNave getEstadoNave() {
        return estadoNave;
    }

    public String getTipoNave() {
        return tipoNave;
    }

    public Coordenadas getCoordenada() {
        return coordenada;
    }

    public String getTirador() {
        return tirador;
    }

    public boolean isPosicionInvalida() {
        return posicionInvalida;
    }

    public boolean isTiempoAgotado() {
        return tiempoAgotado;
    }

    public MarcaCasilla[][] getTablero1() {
        return tablero1;
    }

    public MarcaCasilla[][] getTablero2() {
        return tablero2;
    }

    public List<ConteoNaves> getMarcador1() {
        return marcador1;
    }

    public List<ConteoNaves> getMarcador2() {
        return marcador2;
    }

    public boolean isCodigoInvalido() {
        return codigoInvalido;
    }

    public boolean isPartidaLlena() {
        return partidaLlena;
    }

    public DatosPartida conEstado(EstadoPartida nuevoEstado) {
        return new DatosPartida(nuevoEstado, codigo, jugador1, jugador2, listos, confirmados, jugadorEnTurno, ganador, abandono,
                tiempoRestante, resultado, estadoNave, tipoNave, coordenada, tirador, posicionInvalida,
                tiempoAgotado, tablero1, tablero2, marcador1, marcador2, codigoInvalido, partidaLlena);
    }

    public String aContenido() {
        Map<String, String> campos = new LinkedHashMap<>();
        campos.put("estadoPartida", estadoPartida.name());
        campos.put("codigo", codigo);
        campos.put("jugador1", jugador1);
        campos.put("jugador2", jugador2);
        campos.put("listos", String.join(",", listos));
        campos.put("confirmados", String.join(",", confirmados));
        campos.put("jugadorEnTurno", jugadorEnTurno);
        campos.put("ganador", ganador);
        campos.put("abandono", abandono);
        campos.put("tiempoRestante", String.valueOf(tiempoRestante));
        campos.put("resultado", nombreDe(resultado));
        campos.put("estadoNave", nombreDe(estadoNave));
        campos.put("tipoNave", textoDe(tipoNave));
        if (coordenada != null) {
            campos.put("x", String.valueOf(coordenada.getX()));
            campos.put("y", String.valueOf(coordenada.getY()));
        }
        campos.put("tirador", tirador);
        campos.put("posicionInvalida", String.valueOf(posicionInvalida));
        campos.put("tiempoAgotado", String.valueOf(tiempoAgotado));
        campos.put("tablero1", tableroATexto(tablero1));
        campos.put("tablero2", tableroATexto(tablero2));
        campos.put("marcador1", marcadorATexto(marcador1));
        campos.put("marcador2", marcadorATexto(marcador2));
        campos.put("codigoInvalido", String.valueOf(codigoInvalido));
        campos.put("partidaLlena", String.valueOf(partidaLlena));
        return Campos.codificar(campos);
    }

    public static DatosPartida desdeContenido(String contenido) {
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
        Coordenadas coordenada = null;
        if (campos.containsKey("x")) {
            coordenada = new Coordenadas(Integer.parseInt(campos.get("x")), Integer.parseInt(campos.get("y")));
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
                coordenada,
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
}
