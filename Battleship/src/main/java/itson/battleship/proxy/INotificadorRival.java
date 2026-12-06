package itson.battleship.proxy;

import itson.battleship.dto.DatosPartida;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public interface INotificadorRival {

    void enviarResultado(DatosPartida datos);

    void notificarInicioPartida();
}
