package itson.battleship.model;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public interface IPartida {

    void realizarDisparo(Coordenadas coord);

    boolean jugadoresListos();

    void iniciarPartida();
}