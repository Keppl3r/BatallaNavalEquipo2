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
public class PantallaUnirsePartida implements Observador {

    private IControlador controlador;
    private IModel modelo;
    private Jugador jugador;
    private Scanner scanner;
    private boolean unido;

    public PantallaUnirsePartida(IControlador controlador, IModel modelo, Jugador jugador, Scanner scanner) {
        this.controlador = controlador;
        this.modelo = modelo;
        this.jugador = jugador;
        this.scanner = scanner;
        this.unido = false;
    }

    public boolean iniciar() {
        System.out.println("UNIRSE A PARTIDA");
        while (!unido) {
            System.out.print("Ingresa el codigo (0 para regresar): ");
            String codigo = scanner.nextLine().trim();
            if (codigo.equals("0")) {
                return false;
            }
            hacerClicEnUnirse(codigo);
        }
        return true;
    }

    public void hacerClicEnUnirse(String codigo) {
        controlador.unirsePartida(jugador, codigo);
    }

    @Override
    public void actualizar() {
        if (unido) {
            return;
        }
        if (modelo.hayCodigoInvalido()) {
            mostrarError("No existe una partida con ese codigo");
            return;
        }
        if (modelo.hayPartidaLlena()) {
            mostrarError("Esa partida ya esta llena");
            return;
        }
        List<Jugador> jugadores = modelo.obtenerJugadores();
        if (jugadores.contains(jugador)) {
            unido = true;
            mostrarPersonalizarFlota();
        }
    }

    private void mostrarError(String mensaje) {
        System.out.println(mensaje);
    }

    private void mostrarPersonalizarFlota() {
        System.out.println("Te uniste a la partida, pasando a Personalizar flota");
    }
}
