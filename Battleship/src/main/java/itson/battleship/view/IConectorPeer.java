package itson.battleship.view;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 *          Jonatan Josue Castelo Peraza - 107624
 */
public interface IConectorPeer {

    boolean conectarConHost(String ip);

    void esperarRival();

    void volverAlMenu();
}
