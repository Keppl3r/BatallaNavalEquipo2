package itson.battleship.controller;

import itson.battleship.model.Coordenadas;
import itson.battleship.model.IModel;
import itson.battleship.model.IPartida;
import itson.battleship.model.Jugador;
import itson.battleship.network.DatosPartida;
import itson.battleship.network.IEnviadorResultado;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 * Abandonar partida y envio del resultado al Peer: Luis Francisco Salido Varela - 187523
 */
public class ControladorJuego implements IControlador {

    private IPartida partida;
    private IModel modelo;
    private IEnviadorResultado enviador;

    /** Partida local (sin Peer). */
    public ControladorJuego(IPartida partida) {
        this.partida = partida;
    }

    /** Controlador del Host: ademas del modelo, le entrega los resultados al proxyPeer. */
    public ControladorJuego(IPartida partida, IModel modelo, IEnviadorResultado enviador) {
        this.partida = partida;
        this.modelo = modelo;
        this.enviador = enviador;
    }

    @Override
    public void seleccionarDisparo(Coordenadas coord) {
        partida.realizarDisparo(coord);
    }

    @Override
    public void abandonarPartida(Jugador jugador) {
        partida.abandonarPartida(jugador);
        sincronizarPeer();
    }

    /** Envia al Peer el estado completo de la partida. */
    public void sincronizarPeer() {
        if (enviador == null || modelo == null) {
            return;
        }
        enviador.enviarResultado(armarDatos());
    }

    private DatosPartida armarDatos() {
        return new DatosPartida(
                modelo.obtenerEstadoPartida(),
                nombre(modelo.obtenerJugadorEnTurno()),
                nombre(modelo.obtenerGanador()),
                modelo.hayAbandono());
    }

    private String nombre(Jugador jugador) {
        return jugador == null ? null : jugador.getNombre();
    }
}
