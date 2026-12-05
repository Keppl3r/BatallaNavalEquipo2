package itson.battleship.model;

import itson.battleship.network.DatosPartida;

/**
 * @author Luis Francisco Salido Varela - 187523
 */
public interface ICopiaPartida {

    void actualizarCopia(DatosPartida datos);

    boolean validarDisparo(Coordenadas coord);
}
