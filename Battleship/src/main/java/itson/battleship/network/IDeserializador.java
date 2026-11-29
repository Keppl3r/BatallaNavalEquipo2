package itson.battleship.network;

/**
 * @author Luis Francisco Salido Varela - 187523
 */
public interface IDeserializador {

    Mensaje deserializar(byte[] datos);
}
