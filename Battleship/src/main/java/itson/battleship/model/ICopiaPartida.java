package itson.battleship.model;

import itson.battleship.network.DatosPartida;

/**
 *
 * @author Jonatan Josue Castelo Peraza - 107624
 */
public interface ICopiaPartida {

    void actualizarCopia(DatosPartida datos);

    boolean validarDisparo(Coordenadas coord);
}
