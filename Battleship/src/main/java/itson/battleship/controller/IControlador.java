package itson.battleship.controller;

import itson.battleship.model.Coordenadas;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public interface IControlador {

    void seleccionarDisparo(Coordenadas coord);

    void iniciarPartida();
}