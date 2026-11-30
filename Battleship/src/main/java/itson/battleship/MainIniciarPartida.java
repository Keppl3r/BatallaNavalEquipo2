package itson.battleship;

import itson.battleship.controller.ControladorJuego;
import itson.battleship.controller.IControlador;
import itson.battleship.enums.ColorJugador;
import itson.battleship.enums.EstadoJugador;
import itson.battleship.model.Jugador;
import itson.battleship.model.Partida;
import itson.battleship.proxy.INotificadorRival;
import itson.battleship.proxy.ProxyPeer;
import itson.battleship.view.PantallaLobby;
import java.util.Scanner;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class MainIniciarPartida {

    public static void main(String[] args) {
        Jugador host = new Jugador("rodri", ColorJugador.AZUL);
        Jugador rival = new Jugador("ana", ColorJugador.ROJO);
        host.setEstado(EstadoJugador.LISTO);
        rival.setEstado(EstadoJugador.LISTO);

        Partida partida = new Partida("Batalla Naval", "7T2PU", host, rival, 30);
        INotificadorRival proxyPeer = new ProxyPeer();
        IControlador controlador = new ControladorJuego(partida, proxyPeer);
        Scanner scanner = new Scanner(System.in);

        PantallaLobby pantallaHost = new PantallaLobby(controlador, partida, host, scanner);
        PantallaLobby pantallaRival = new PantallaLobby(controlador, partida, rival, scanner);
        partida.agregarObservador(pantallaHost);
        partida.agregarObservador(pantallaRival);

        pantallaHost.iniciar();
    }
}
