package itson.battleship.view;

import itson.battleship.controller.IControlador;
import itson.battleship.enums.EstadoJugador;
import itson.battleship.enums.EstadoPartida;
import itson.battleship.model.IModel;
import itson.battleship.model.Jugador;
import itson.battleship.observer.Observador;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class PantallaLobby implements Observador {

    private IControlador controlador;
    private IModel modelo;
    private Jugador jugador;
    private Scanner scanner;

    public PantallaLobby(IControlador controlador, IModel modelo, Jugador jugador, Scanner scanner) {
        this.controlador = controlador;
        this.modelo = modelo;
        this.jugador = jugador;
        this.scanner = scanner;
    }

    public void iniciar() {
        mostrarLobby();
        while (modelo.obtenerEstadoPartida() == EstadoPartida.ESPERANDO_JUGADOR) {
            if (!botonHabilitado()) {
                imprimir("Iniciar partida esta deshabilitado, el rival aun no esta listo");
                return;
            }
            System.out.print("[" + jugador.getNombre() + "] Escribe 1 para iniciar partida: ");
            if (!scanner.hasNextLine()) {
                return;
            }
            String opcion = scanner.nextLine().trim();
            if (opcion.equals("1")) {
                hacerClicEnIniciarPartida();
            } else {
                imprimir("Opcion no valida");
            }
        }
    }

    public void hacerClicEnIniciarPartida() {
        controlador.iniciarPartida();
    }

    @Override
    public void actualizar() {
        if (modelo.obtenerEstadoPartida() == EstadoPartida.ESPERANDO_TABLEROS) {
            mostrarColocarNaves();
        }
    }

    private void mostrarColocarNaves() {
        imprimir("La partida inicio, pasando a Colocar naves");
    }

    private void mostrarLobby() {
        imprimir("LOBBY - Codigo de la sala: " + modelo.obtenerCodigo());
        List<Jugador> jugadores = modelo.obtenerJugadores();
        for (int i = 0; i < jugadores.size(); i++) {
            Jugador j = jugadores.get(i);
            String estado = "Sin confirmar";
            if (j.getEstado() == EstadoJugador.LISTO) {
                estado = "Listo";
            }
            if (i == 0) {
                imprimir("HOST: " + j.getNombre() + " - " + estado);
            } else {
                imprimir(j.getNombre() + " - " + estado);
            }
        }
        if (jugadores.size() < 2) {
            imprimir("Esperando rival...");
        }
    }

    private boolean botonHabilitado() {
        List<Jugador> jugadores = modelo.obtenerJugadores();
        if (jugadores.size() < 2) {
            return false;
        }
        for (Jugador j : jugadores) {
            if (j.getEstado() != EstadoJugador.LISTO) {
                return false;
            }
        }
        return true;
    }

    private void imprimir(String mensaje) {
        System.out.println("[" + jugador.getNombre() + "] " + mensaje);
    }
}