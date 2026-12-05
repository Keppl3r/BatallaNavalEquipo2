package itson.battleship.app;

import itson.battleship.enums.ColorJugador;
import itson.battleship.enums.EstadoPartida;
import itson.battleship.model.Jugador;
import itson.battleship.network.Conexion;
import itson.battleship.network.Emisor;
import itson.battleship.network.Receptor;
import itson.battleship.network.Serializador;
import itson.battleship.peer.ControladorPeer;
import itson.battleship.peer.PantallaPeer;
import itson.battleship.peer.PartidaCopia;
import java.io.IOException;
import java.util.Scanner;

/**
 * Equipo Peer: se conecta al Host.
 * Uso: java itson.battleship.app.MainPeer [ip-del-host] [puerto]   (por defecto localhost y 4000)
 *
 * @author Luis Francisco Salido Varela - 187523
 */
public class MainPeer {

    public static void main(String[] args) throws IOException, InterruptedException {
        String ip = args.length > 0 ? args[0] : "localhost";
        int puerto = args.length > 1 ? Integer.parseInt(args[1]) : 4000;

        Jugador jugador = new Jugador("Jugador 2", ColorJugador.ROJO, null);
        PartidaCopia copia = new PartidaCopia();

        System.out.println("[Peer] Conectando con el Host en " + ip + ":" + puerto + "...");
        Conexion conexion = Conexion.conectarAHost(ip, puerto);
        System.out.println("[Peer] Conectado");

        Serializador serializador = new Serializador();
        Emisor emisor = new Emisor(serializador, conexion);
        ControladorPeer controlador = new ControladorPeer(copia, emisor);
        Receptor receptor = new Receptor(conexion, serializador);
        receptor.setReceptorCopia(controlador);

        Scanner scanner = new Scanner(System.in);
        PantallaPeer pantalla = new PantallaPeer(controlador, copia, jugador, scanner);
        copia.agregarObservador(pantalla);
        receptor.iniciar();

        for (int i = 0; i < 100 && copia.obtenerEstadoPartida() == EstadoPartida.ESPERANDO_JUGADOR; i++) {
            Thread.sleep(100);
        }
        pantalla.iniciar();
        Thread.sleep(300);
        conexion.cerrar();
    }
}
