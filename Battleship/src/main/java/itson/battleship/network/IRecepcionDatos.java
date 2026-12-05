package itson.battleship.network;

/**
 * @author Luis Francisco Salido Varela - 187523
 */
public interface IRecepcionDatos {

    /** Bloquea hasta recibir datos. Devuelve null si el otro equipo cerro la conexion. */
    byte[] recibir();
}
