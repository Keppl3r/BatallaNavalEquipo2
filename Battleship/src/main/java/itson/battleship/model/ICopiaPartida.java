package itson.battleship.model;

import itson.battleship.enums.ResultadoColocacion;
import itson.battleship.network.DatosPartida;
import java.util.List;

/**
 * @author Luis Francisco Salido Varela - 187523
 */
public interface ICopiaPartida {

    void actualizarCopia(DatosPartida datos);

    boolean validarDisparo(Coordenadas coord);

    ResultadoColocacion colocarNave(Jugador jugador, Nave nave, Coordenadas coord);

    void limpiarTablero(Jugador jugador);

    boolean confirmarTablero(Jugador jugador);

    List<Nave> obtenerFlota();
}
