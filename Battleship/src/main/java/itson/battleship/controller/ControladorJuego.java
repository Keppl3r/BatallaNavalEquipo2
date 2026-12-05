package itson.battleship.controller;

import itson.battleship.model.Coordenadas;
import itson.battleship.model.Jugador;
import itson.battleship.model.IPartida;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class ControladorJuego implements IControlador {

    private IPartida partida;

    public ControladorJuego(IPartida partida) {
        this.partida = partida;
    }

    @Override
    public void crearPartida(Jugador host) {
        partida.crearPartida(host);
    }

    @Override
    public void unirsePartida(Jugador rival, String codigo) {
        partida.unirsePartida(rival, codigo);
    }

    @Override
    public void seleccionarDisparo(Coordenadas coord) {
        partida.realizarDisparo(coord);
    }
}
