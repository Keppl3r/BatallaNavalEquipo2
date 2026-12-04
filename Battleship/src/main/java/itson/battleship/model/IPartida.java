package itson.battleship.model;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public interface IPartida {

    void realizarDisparo(Coordenadas coord);

    void marcarListo(Jugador jugador);

    boolean jugadoresListos();

    void iniciarPartida();
}