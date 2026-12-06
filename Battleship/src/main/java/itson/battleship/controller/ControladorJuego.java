package itson.battleship.controller;

import itson.battleship.model.Coordenadas;
import itson.battleship.model.IModel;
import itson.battleship.model.IPartida;
import itson.battleship.model.Jugador;
import itson.battleship.network.DatosPartida;
import itson.battleship.proxy.INotificadorRival;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class ControladorJuego implements IControlador {

    private IPartida partida;
    private IModel modelo;
    private INotificadorRival notificadorRival;

    public ControladorJuego(IPartida partida) {
        this.partida = partida;
    }

    public ControladorJuego(IPartida partida, IModel modelo, INotificadorRival notificadorRival) {
        this.partida = partida;
        this.modelo = modelo;
        this.notificadorRival = notificadorRival;
    }

    @Override
    public void seleccionarDisparo(Coordenadas coord) {
        partida.realizarDisparo(coord);
    }

    @Override
    public void marcarListo(Jugador jugador) {
        partida.marcarListo(jugador);
        if (notificadorRival != null) {
            notificadorRival.enviarResultado(DatosPartida.desdeModelo(modelo));
        }
    }

    @Override
    public void iniciarPartida() {
        if (!partida.jugadoresListos()) {
            return;
        }
        partida.iniciarPartida();
        if (notificadorRival != null) {
            notificadorRival.notificarInicioPartida();
        }
    }
}
