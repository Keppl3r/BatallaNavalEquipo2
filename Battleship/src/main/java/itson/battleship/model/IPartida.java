package itson.battleship.model;

import itson.battleship.enums.ColorJugador;
import itson.battleship.enums.ResultadoColocacion;
import itson.battleship.network.DatosPartida;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 *          Kevin Adrian Mendoza Moreno - 215752
 *          David Duarte - 228615
 *          Luis Francisco Salido Varela - 187523
 *          Jonatan Josue Castelo Peraza - 107624
 */
public interface IPartida {

    DatosPartida realizarDisparo(Coordenadas coord);

    DatosPartida revisarTiempo();

    void marcarListo(Jugador jugador);

    boolean jugadoresListos();

    void iniciarPartida();

    DatosPartida obtenerDatos();

    ResultadoColocacion colocarNave(Jugador jugador, Nave nave, Coordenadas coord);

    void limpiarTablero(Jugador jugador);

    boolean confirmarTablero(Jugador jugador);

    boolean tablerosConfirmados();

    void iniciar();

    void cambiarNombre(Jugador jugador, String nombre);

    void seleccionarColor(Jugador jugador, ColorJugador color);

    boolean confirmarPerfil(Jugador jugador);

    void abandonarPartida(Jugador jugador);

    void crearPartida(Jugador host);

    void unirsePartida(Jugador rival, String codigo);
}
