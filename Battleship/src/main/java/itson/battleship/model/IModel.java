package itson.battleship.model;

import itson.battleship.enums.ResultadoDisparo;
import itson.battleship.enums.EstadoPartida;
import itson.battleship.enums.EstadoNave;
import java.util.List;

/**
 *
 * @author Jonatan Castelo - 107624
 * 
 */
public interface IModel {

    EstadoPartida obtenerEstadoPartida();

    boolean hayCodigoInvalido();

    boolean hayPartidaLlena();

    Jugador obtenerGanador();

    Jugador obtenerJugadorEnTurno();

    int obtenerTiempoRestante();

    ResultadoDisparo obtenerResultadoDisparo();

    EstadoNave obtenerEstadoNaveImpactada();

    String obtenerTipoNaveImpactada();

    boolean hayPosicionInvalida();

    boolean hayTiempoAgotado();

    boolean esCoordenadaDentroDelTablero(Coordenadas coord);

    String obtenerCodigo();

    List<Jugador> obtenerJugadores();
}