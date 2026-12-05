package itson.battleship.view;

import itson.battleship.controller.IControlador;
import itson.battleship.model.IModel;
import itson.battleship.model.Jugador;
import itson.battleship.observer.Observador;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author
 */
public class PantallaMenu implements Observador {

    private IControlador controlador;
    private IModel modelo;
    private Jugador jugador;
    private Scanner scanner;

    public PantallaMenu(IControlador controlador, IModel modelo, Jugador jugador, Scanner scanner) {
        this.controlador = controlador;
        this.modelo = modelo;
        this.jugador = jugador;
        this.scanner = scanner;
    }

    public int iniciar() {
        System.out.println("BATTLESHIP");
        System.out.println("1. Crear partida");
        System.out.println("2. Unirse a partida");
        System.out.println("3. Salir");
        while (true) {
            System.out.print("Elige una opcion: ");
            if (!scanner.hasNextLine()) {
                return 3;
            }
            String opcion = scanner.nextLine().trim();
            if (opcion.equals("1")) {
                return 1;
            } else if (opcion.equals("2")) {
                return 2;
            } else if (opcion.equals("3")) {
                return 3;
            }
            System.out.println("Opcion no valida");
        }
    }

    public void hacerClicEnCrearPartida() {
        mostrarConfirmacion();
    }

    public void hacerClicEnConfirmar() {
        controlador.crearPartida(jugador);
    }

    public void hacerClicEnUnirsePartida() {
        mostrarUnirsePartida();
    }

    @Override
    public void actualizar() {
        List<Jugador> jugadores = modelo.obtenerJugadores();
        if (jugadores.contains(jugador)) {
            mostrarPersonalizarFlota();
        }
    }

    private void mostrarConfirmacion() {
        System.out.println("Crear partida");
        System.out.println("Se creara una partida nueva. Deseas continuar?");
        System.out.println("1. Crear");
        System.out.println("2. Cancelar");
    }

    private void mostrarUnirsePartida() {
        System.out.println("Abriendo Unirse a partida");
    }

    private void mostrarPersonalizarFlota() {
        System.out.println("Partida creada, pasando a Personalizar flota");
    }
}
