package itson.battleship.dto;

import itson.battleship.enums.EstadoNave;
import itson.battleship.enums.EstadoPartida;
import itson.battleship.enums.MarcaCasilla;
import itson.battleship.enums.ResultadoDisparo;
import java.util.List;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 *          Luis Francisco Salido Varela - 187523
 *          Jonatan Josue Castelo Peraza - 107624
 */
public class DatosPartida {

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
    private int coordenadaX;
    private int coordenadaY;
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
            String tipoNave, int coordenadaX, int coordenadaY, String tirador, boolean posicionInvalida,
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
        this.coordenadaX = coordenadaX;
        this.coordenadaY = coordenadaY;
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

    public int getCoordenadaX() {
        return coordenadaX;
    }

    public int getCoordenadaY() {
        return coordenadaY;
    }

    public boolean hayCoordenada() {
        return coordenadaX >= 0 && coordenadaY >= 0;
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
                tiempoRestante, resultado, estadoNave, tipoNave, coordenadaX, coordenadaY, tirador, posicionInvalida,
                tiempoAgotado, tablero1, tablero2, marcador1, marcador2, codigoInvalido, partidaLlena);
    }
}
