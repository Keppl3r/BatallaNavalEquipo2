package itson.battleship;

import itson.battleship.controller.ControladorJuego;
import itson.battleship.controller.IControlador;
import itson.battleship.enums.ColorJugador;
import itson.battleship.enums.EstadoJugador;
import itson.battleship.enums.EstadoPartida;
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

        Partida partida = new Partida("Batalla Naval", "7T2PU", host, rival, 30);
        INotificadorRival proxyPeer = new ProxyPeer();
        IControlador controlador = new ControladorJuego(partida, proxyPeer);

        PantallaLobby pantallaHost = new PantallaLobby(controlador, partida, host);
        PantallaLobby pantallaRival = new PantallaLobby(controlador, partida, rival);
        partida.agregarObservador(pantallaHost);
        partida.agregarObservador(pantallaRival);

        pantallaHost.iniciar();
        pantallaRival.iniciar();

        Scanner scanner = new Scanner(System.in);
        while (partida.obtenerEstadoPartida() == EstadoPartida.ESPERANDO_JUGADOR) {
            System.out.print("Escribe 2 para que " + rival.getNombre() + " presione Listo o 1 para que "
                    + host.getNombre() + " presione Iniciar partida: ");
            if (!scanner.hasNextLine()) {
                return;
            }
            String opcion = scanner.nextLine().trim();
            if (opcion.equals("1")) {
                pantallaHost.hacerClicEnIniciarPartida();
                if (partida.obtenerEstadoPartida() == EstadoPartida.ESPERANDO_JUGADOR) {
                    System.out.println("Para iniciar la partida, " + rival.getNombre() + " debe presionar Listo");
                }
            } else if (opcion.equals("2")) {
                pantallaRival.hacerClicEnListo();
            } else {
                System.out.println("Opcion no valida");
            }
        }
    }
}