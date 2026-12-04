package itson.battleship.view;

import itson.battleship.controller.IControlador;
import itson.battleship.enums.EstadoJugador;
import itson.battleship.enums.EstadoPartida;
import itson.battleship.model.IModel;
import itson.battleship.model.Jugador;
import itson.battleship.observer.Observador;
import java.util.List;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class PantallaLobby implements Observador {

    private IControlador controlador;
    private IModel modelo;
    private Jugador jugador;

    public PantallaLobby(IControlador controlador, IModel modelo, Jugador jugador) {
        this.controlador = controlador;
        this.modelo = modelo;
        this.jugador = jugador;
    }

    public void iniciar() {
        mostrarLobby();
    }

    public void hacerClicEnListo() {
        controlador.marcarListo(jugador);
    }

    public void hacerClicEnIniciarPartida() {
        controlador.iniciarPartida();
    }

    @Override
    public void actualizar() {
        if (modelo.obtenerEstadoPartida() == EstadoPartida.ESPERANDO_TABLEROS) {
            mostrarColocarNaves();
        } else {
            mostrarLobby();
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
        if (esHost(jugadores)) {
            if (botonHabilitado(jugadores)) {
                imprimir("Iniciar partida habilitado");
            } else if (jugadores.size() < 2) {
                imprimir("Iniciar partida deshabilitado");
            } else {
                imprimir("Iniciar partida deshabilitado, " + jugadores.get(1).getNombre()
                        + " debe presionar Listo para poder iniciar la partida");
            }
        }
    }

    private boolean esHost(List<Jugador> jugadores) {
        return !jugadores.isEmpty() && jugadores.get(0) == jugador;
    }

    private boolean botonHabilitado(List<Jugador> jugadores) {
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