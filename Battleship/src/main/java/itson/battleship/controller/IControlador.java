package itson.battleship.controller;

import itson.battleship.model.Coordenadas;
import itson.battleship.model.Jugador;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public interface IControlador {

    void crearPartida(Jugador host);

    void unirsePartida(Jugador rival, String codigo);

    void seleccionarDisparo(Coordenadas coord);
}
