package itson.battleship.model;

import itson.battleship.network.DatosPartida;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public interface IPartida {

    DatosPartida realizarDisparo(Coordenadas coord);

    DatosPartida revisarTiempo();
}
