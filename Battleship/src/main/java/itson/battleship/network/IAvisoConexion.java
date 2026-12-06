package itson.battleship.network;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public interface IAvisoConexion {

    void conexionLista(Conexion conexion);

    void conexionFallida(String motivo);
}
