package itson.battleship.controller;

import itson.battleship.enums.ColorJugador;
import itson.battleship.enums.OrientacionNave;
import itson.battleship.enums.ResultadoColocacion;
import itson.battleship.model.Coordenadas;
import itson.battleship.model.Jugador;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 *          Kevin Adrian Mendoza Moreno - 215752
 *          David Duarte - 228615
 *          Luis Francisco Salido Varela - 187523
 *          Jonatan Josue Castelo Peraza - 107624
 */
public interface IControlador {

    void seleccionarDisparo(Coordenadas coord);

    void marcarListo(Jugador jugador);

    void iniciarPartida();

    ResultadoColocacion colocarNave(Jugador jugador, String tipo, OrientacionNave orientacion, Coordenadas coord);

    void limpiarTablero(Jugador jugador);

    void confirmarTablero(Jugador jugador);

    void cambiarNombre(Jugador jugador, String nombre);

    void seleccionarColor(Jugador jugador, ColorJugador color);

    void confirmarPerfil(Jugador jugador);

    void abandonarPartida(Jugador jugador);

    void crearPartida(Jugador host);

    void unirsePartida(Jugador rival, String codigo);
}
