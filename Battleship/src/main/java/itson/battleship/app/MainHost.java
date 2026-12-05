package itson.battleship.app;

import itson.battleship.controller.ControladorJuego;
import itson.battleship.enums.ColorJugador;
import itson.battleship.enums.EstadoPartida;
import itson.battleship.model.Jugador;
import itson.battleship.model.Partida;
import itson.battleship.network.Conexion;
import itson.battleship.network.Emisor;
import itson.battleship.network.Receptor;
import itson.battleship.network.Serializador;
import itson.battleship.proxy.ProxyPeer;
import itson.battleship.view.PantallaPrincipal;
import java.io.IOException;
import java.util.Scanner;

/**
 * Equipo Host: crea la partida, abre el puerto y espera al Peer.
 * Uso: java itson.battleship.app.MainHost [puerto]   (por defecto 4000)
 *
 * @author Luis Francisco Salido Varela - 187523
 */
public class MainHost {

    public static void main(String[] args) throws IOException, InterruptedException {
        int puerto = args.length > 0 ? Integer.parseInt(args[0]) : 4000;

        Jugador jugador1 = new Jugador("Jugador 1", ColorJugador.AZUL, TablerosDemo.tablero1());
        Jugador jugador2 = new Jugador("Jugador 2", ColorJugador.ROJO, TablerosDemo.tablero2());
        jugador1.confirmarTablero();
        jugador2.confirmarTablero();
        Partida partida = new Partida("Batalla Naval", jugador1, jugador2, 30);

        System.out.println("[Host] Esperando al oponente en el puerto " + puerto + "...");
        Conexion conexion = Conexion.esperarPeer(puerto);
        System.out.println("[Host] Oponente conectado");

        Serializador serializador = new Serializador();
        Emisor emisor = new Emisor(serializador, conexion);
        ProxyPeer proxyPeer = new ProxyPeer(emisor, jugador2);
        ControladorJuego controlador = new ControladorJuego(partida, partida, proxyPeer);
        proxyPeer.setControlador(controlador);

        Receptor receptor = new Receptor(conexion, serializador);
        receptor.setReceptorIntencion(proxyPeer);

        partida.iniciar();
        Scanner scanner = new Scanner(System.in);
        PantallaPrincipal pantalla = new PantallaPrincipal(controlador, partida, jugador1, scanner);
        partida.agregarObservador(pantalla);

        receptor.iniciar();
        controlador.sincronizarPeer();

        while (partida.obtenerEstadoPartida() == EstadoPartida.EN_CURSO) {
            if (partida.obtenerJugadorEnTurno() == jugador1) {
                pantalla.iniciar();
            } else {
                Thread.sleep(200);
            }
        }
        Thread.sleep(300);
        conexion.cerrar();
    }
}
