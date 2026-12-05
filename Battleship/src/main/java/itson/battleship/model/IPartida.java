package itson.battleship.model;

/**
 *
 * @author Jonatan Castelo - 107624
 * 
 */
public interface IPartida {

    void crearPartida(Jugador host);

    void unirsePartida(Jugador rival, String codigo);

    void realizarDisparo(Coordenadas coord);
}
