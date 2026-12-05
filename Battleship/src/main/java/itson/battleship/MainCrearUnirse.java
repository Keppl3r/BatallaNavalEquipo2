package itson.battleship;

import itson.battleship.controller.ControladorJuego;
import itson.battleship.controller.IControlador;
import itson.battleship.enums.ColorJugador;
import itson.battleship.model.Jugador;
import itson.battleship.model.Partida;
import itson.battleship.model.Tablero;
import itson.battleship.view.PantallaMenu;
import itson.battleship.view.PantallaUnirsePartida;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author
 */
public class MainCrearUnirse {

    public static void main(String[] args) {
        Partida partida = new Partida("Batalla Naval", 30);
        IControlador controlador = new ControladorJuego(partida);
        Jugador host = new Jugador("rodri", ColorJugador.AZUL, new Tablero(10, 10));
        Jugador rival = new Jugador("ana", ColorJugador.ROJO, new Tablero(10, 10));
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Equipo del host (" + host.getNombre() + ") ---");
        PantallaMenu menuHost = new PantallaMenu(controlador, partida, host, scanner);
        partida.agregarObservador(menuHost);
        while (!partida.obtenerJugadores().contains(host)) {
            int opcion = menuHost.iniciar();
            if (opcion == 3) {
                return;
            }
            if (opcion == 2) {
                System.out.println("Todavia no hay partidas. Primero el host debe crear una");
            } else {
                menuHost.hacerClicEnCrearPartida();
                System.out.print("Elige una opcion: ");
                String respuesta = scanner.nextLine().trim();
                if (respuesta.equals("1")) {
                    menuHost.hacerClicEnConfirmar();
                }
            }
        }
        partida.quitarObservador(menuHost);
        System.out.println("Codigo de la partida: " + partida.obtenerCodigo());

        System.out.println("--- Equipo del rival (" + rival.getNombre() + ") ---");
        PantallaMenu menuRival = new PantallaMenu(controlador, partida, rival, scanner);
        boolean unido = false;
        while (!unido) {
            int opcion = menuRival.iniciar();
            if (opcion == 3) {
                return;
            }
            if (opcion == 1) {
                System.out.println("En esta prueba el rival se une a la partida del host");
            } else {
                menuRival.hacerClicEnUnirsePartida();
                PantallaUnirsePartida pantallaUnirse = new PantallaUnirsePartida(controlador, partida, rival, scanner);
                partida.agregarObservador(pantallaUnirse);
                unido = pantallaUnirse.iniciar();
                partida.quitarObservador(pantallaUnirse);
            }
        }

        List<Jugador> jugadores = partida.obtenerJugadores();
        System.out.println("Jugadores en la partida " + partida.obtenerCodigo() + ":");
        for (Jugador jugador : jugadores) {
            System.out.println("- " + jugador.getNombre());
        }
    }
}
