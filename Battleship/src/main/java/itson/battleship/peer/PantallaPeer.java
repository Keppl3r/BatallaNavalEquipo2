package itson.battleship.peer;

import itson.battleship.controller.IControlador;
import itson.battleship.enums.EstadoPartida;
import itson.battleship.model.IModel;
import itson.battleship.model.Jugador;
import itson.battleship.observer.Observador;
import java.util.Scanner;

/**
 * Vista (consola) del Peer. Desde aqui el jugador puede abandonar la partida.
 *
 * @author Luis Francisco Salido Varela - 187523
 */
public class PantallaPeer implements Observador {

    private final IControlador controlador;
    private final IModel modelo;
    private final Jugador jugador;
    private final Scanner scanner;

    public PantallaPeer(IControlador controlador, IModel modelo, Jugador jugador, Scanner scanner) {
        this.controlador = controlador;
        this.modelo = modelo;
        this.jugador = jugador;
        this.scanner = scanner;
    }

    public void iniciar() {
        while (modelo.obtenerEstadoPartida() == EstadoPartida.EN_CURSO) {
            System.out.print("[" + jugador.getNombre() + "] Escribe ABANDONAR para abandonar la partida: ");
            if (!scanner.hasNextLine()) {
                System.exit(0);
            }
            String texto = scanner.nextLine().trim();
            if (texto.equalsIgnoreCase("ABANDONAR")) {
                confirmarAbandono();
            } else if (modelo.obtenerEstadoPartida() == EstadoPartida.EN_CURSO) {
                imprimir("Opcion no valida. El disparo por red no es parte de este caso de uso");
            }
        }
    }

    private void confirmarAbandono() {
        System.out.print("[" + jugador.getNombre() + "] Estas seguro de abandonar la partida? (S/N): ");
        if (!scanner.hasNextLine()) {
            System.exit(0);
        }
        String respuesta = scanner.nextLine().trim();
        if (!respuesta.equalsIgnoreCase("S")) {
            imprimir("Continuas en la partida");
            return;
        }
        controlador.abandonarPartida(jugador);
        esperarResultado();
    }

    /** El Peer actualiza su copia hasta que el Host responde, asi que se espera un momento. */
    private void esperarResultado() {
        for (int i = 0; i < 50 && modelo.obtenerEstadoPartida() == EstadoPartida.EN_CURSO; i++) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    private void imprimir(String mensaje) {
        System.out.println("[" + jugador.getNombre() + "] " + mensaje);
    }

    @Override
    public void actualizarPantalla() {
        if (modelo.hayAbandono()) {
            String ganador = modelo.obtenerGanador().getNombre();
            if (ganador.equals(jugador.getNombre())) {
                imprimir("FELICIDADES Ganaste, el rival abandono la partida");
            } else {
                imprimir("Abandonaste la partida. Gano " + ganador);
            }
            imprimir("Partida finalizada");
        } else if (modelo.obtenerEstadoPartida() == EstadoPartida.EN_CURSO) {
            imprimir("Partida en curso. Turno de " + modelo.obtenerJugadorEnTurno().getNombre());
        }
    }
}
