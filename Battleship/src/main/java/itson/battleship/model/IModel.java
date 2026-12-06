package itson.battleship.model;

import itson.battleship.dto.ConteoNaves;
import itson.battleship.enums.EstadoNave;
import itson.battleship.enums.EstadoPartida;
import itson.battleship.enums.MarcaCasilla;
import itson.battleship.enums.ResultadoDisparo;
import java.util.List;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 *          Kevin Adrian Mendoza Moreno - 215752
 *          David Duarte - 228615
 *          Luis Francisco Salido Varela - 187523
 *          Jonatan Josue Castelo Peraza - 107624
 */
public interface IModel {

    EstadoPartida obtenerEstadoPartida();

    Jugador obtenerGanador();

    Jugador obtenerJugadorEnTurno();

    int obtenerTiempoRestante();

    ResultadoDisparo obtenerResultadoDisparo();

    Coordenadas obtenerCoordenadaDisparo();

    EstadoNave obtenerEstadoNaveImpactada();

    String obtenerTipoNaveImpactada();

    boolean hayPosicionInvalida();

    boolean hayTiempoAgotado();

    boolean esCoordenadaDentroDelTablero(Coordenadas coord);

    String obtenerCodigo();

    List<Jugador> obtenerJugadores();

    Jugador obtenerTirador();

    MarcaCasilla[][] obtenerTablero(Jugador jugador);

    List<ConteoNaves> obtenerMarcador(Jugador jugador);

    int obtenerNavesPendientes(Jugador jugador, String tipo);

    boolean estaFlotaCompleta(Jugador jugador);

    boolean[][] obtenerCasillasOcupadas(Jugador jugador);

    boolean tableroConfirmado(Jugador jugador);

    boolean tablerosConfirmados();

    boolean haElegidoNombre(Jugador jugador);

    boolean haElegidoColor(Jugador jugador);

    boolean hayNombreInvalido(Jugador jugador);

    boolean hayColorInvalido(Jugador jugador);

    boolean perfilConfirmado(Jugador jugador);

    boolean hayAbandono();

    boolean hayCodigoInvalido();

    boolean hayPartidaLlena();
}
