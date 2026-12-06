package itson.battleship.network;

import itson.battleship.dto.DatosPartida;

/**
 * @author Luis Francisco Salido Varela - 187523
 */
public interface IEnviadorResultado {

    void enviarResultado(DatosPartida datos);
}
