package itson.battleship.controller;

import itson.battleship.enums.ColorJugador;
import itson.battleship.enums.OrientacionNave;
import itson.battleship.enums.ResultadoColocacion;
import itson.battleship.model.Barco;
import itson.battleship.model.Coordenadas;
import itson.battleship.model.Crucero;
import itson.battleship.model.IPartida;
import itson.battleship.model.Jugador;
import itson.battleship.model.Nave;
import itson.battleship.model.PortaAviones;
import itson.battleship.model.Submarino;
import itson.battleship.network.DatosPartida;
import itson.battleship.proxy.INotificadorRival;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 *          Kevin Adrian Mendoza Moreno - 215752
 *          David Duarte - 228615
 *          Luis Francisco Salido Varela - 187523
 *          Jonatan Josue Castelo Peraza - 107624
 */
public class ControladorJuego implements IControlador {

    private IPartida partida;
    private INotificadorRival notificadorRival;

    public ControladorJuego(IPartida partida) {
        this.partida = partida;
    }

    public ControladorJuego(IPartida partida, INotificadorRival notificadorRival) {
        this.partida = partida;
        this.notificadorRival = notificadorRival;
    }

    public void setNotificadorRival(INotificadorRival notificadorRival) {
        this.notificadorRival = notificadorRival;
    }

    @Override
    public void crearPartida(Jugador host) {
        partida.crearPartida(host);
    }

    @Override
    public void unirsePartida(Jugador rival, String codigo) {
        partida.unirsePartida(rival, codigo);
        enviarAlRival(partida.obtenerDatos());
    }

    @Override
    public void seleccionarDisparo(Coordenadas coord) {
        DatosPartida datos = partida.realizarDisparo(coord);
        enviarAlRival(datos);
    }

    @Override
    public void marcarListo(Jugador jugador) {
        partida.marcarListo(jugador);
        enviarAlRival(partida.obtenerDatos());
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

    @Override
    public ResultadoColocacion colocarNave(Jugador jugador, String tipo, OrientacionNave orientacion, Coordenadas coord) {
        return partida.colocarNave(jugador, crearNave(tipo, orientacion), coord);
    }

    @Override
    public void limpiarTablero(Jugador jugador) {
        partida.limpiarTablero(jugador);
    }

    @Override
    public void confirmarTablero(Jugador jugador) {
        if (!partida.confirmarTablero(jugador)) {
            return;
        }
        if (partida.tablerosConfirmados()) {
            partida.iniciar();
        }
        enviarAlRival(partida.obtenerDatos());
    }

    @Override
    public void cambiarNombre(Jugador jugador, String nombre) {
        partida.cambiarNombre(jugador, nombre);
        enviarAlRival(partida.obtenerDatos());
    }

    @Override
    public void seleccionarColor(Jugador jugador, ColorJugador color) {
        partida.seleccionarColor(jugador, color);
    }

    @Override
    public void confirmarPerfil(Jugador jugador) {
        partida.confirmarPerfil(jugador);
    }

    @Override
    public void abandonarPartida(Jugador jugador) {
        partida.abandonarPartida(jugador);
        enviarAlRival(partida.obtenerDatos());
    }

    public void revisarTiempo() {
        DatosPartida datos = partida.revisarTiempo();
        if (datos != null) {
            enviarAlRival(datos);
        }
    }

    private Nave crearNave(String tipo, OrientacionNave orientacion) {
        switch (tipo) {
            case "PortaAviones":
                return new PortaAviones(orientacion);
            case "Crucero":
                return new Crucero(orientacion);
            case "Submarino":
                return new Submarino(orientacion);
            default:
                return new Barco(orientacion);
        }
    }

    private void enviarAlRival(DatosPartida datos) {
        if (notificadorRival != null) {
            notificadorRival.enviarResultado(datos);
        }
    }
}
