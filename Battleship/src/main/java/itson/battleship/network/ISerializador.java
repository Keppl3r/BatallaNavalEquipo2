package itson.battleship.network;

/**
 * @author Luis Francisco Salido Varela - 187523
 */
public interface ISerializador {

    byte[] serializar(Mensaje mensaje);
}
