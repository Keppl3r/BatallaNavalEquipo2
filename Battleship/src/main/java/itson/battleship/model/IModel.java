package itson.battleship.model;

import itson.battleship.enums.ResultadoDisparo;
import itson.battleship.enums.EstadoPartida;
import itson.battleship.enums.EstadoNave;
import itson.battleship.enums.MarcaCasilla;
import java.util.List;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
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
}
