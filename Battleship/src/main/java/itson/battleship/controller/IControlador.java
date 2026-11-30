package itson.battleship.controller;

import itson.battleship.model.Coordenadas;
import itson.battleship.model.Jugador;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public interface IControlador {

    void seleccionarDisparo(Coordenadas coord);

    void marcarListo(Jugador jugador);

    void iniciarPartida();
}