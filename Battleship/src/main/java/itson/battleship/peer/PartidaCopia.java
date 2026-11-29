package itson.battleship.peer;

import itson.battleship.enums.EstadoNave;
import itson.battleship.enums.EstadoPartida;
import itson.battleship.enums.ResultadoDisparo;
import itson.battleship.model.Coordenadas;
import itson.battleship.model.ICopiaPartida;
import itson.battleship.model.IModel;
import itson.battleship.model.Jugador;
import itson.battleship.network.DatosPartida;
import itson.battleship.observer.Observado;
import itson.battleship.observer.Observador;
import java.util.ArrayList;
import java.util.List;

/**
 * Modelo del Peer: copia de la partida que se actualiza con lo que el Host le envia.
 * Version minima: solo guarda lo necesario para el caso de uso Abandonar partida.
 *
 * @author Luis Francisco Salido Varela - 187523
 */
public class PartidaCopia implements ICopiaPartida, IModel, Observado {

    private static final int TAMANO_TABLERO = 10;

    private volatile EstadoPartida estado = EstadoPartida.ESPERANDO_JUGADOR;
    private Jugador jugadorEnTurno;
    private Jugador ganador;
    private boolean abandono;
    private final List<Observador> observadores = new ArrayList<>();

    @Override
    public void actualizarCopia(DatosPartida datos) {
        this.jugadorEnTurno = crearJugador(datos.getJugadorEnTurno());
        this.ganador = crearJugador(datos.getGanador());
        this.abandono = datos.isAbandono();
        this.estado = datos.getEstadoPartida();
        notificarObservadores();
    }

    @Override
    public boolean validarDisparo(Coordenadas coord) {
        return coord.getX() >= 0 && coord.getX() < TAMANO_TABLERO
                && coord.getY() >= 0 && coord.getY() < TAMANO_TABLERO;
    }

    private Jugador crearJugador(String nombre) {
        return nombre == null ? null : new Jugador(nombre, null, null);
    }

    @Override
    public void agregarObservador(Observador observador) {
        observadores.add(observador);
    }

    @Override
    public void quitarObservador(Observador observador) {
        observadores.remove(observador);
    }

    @Override
    public void notificarObservadores() {
        for (Observador observador : observadores) {
            observador.actualizarPantalla();
        }
    }

    @Override
    public EstadoPartida obtenerEstadoPartida() {
        return estado;
    }

    @Override
    public Jugador obtenerGanador() {
        return ganador;
    }

    @Override
    public Jugador obtenerJugadorEnTurno() {
        return jugadorEnTurno;
    }

    @Override
    public int obtenerTiempoRestante() {
        return 0;
    }

    @Override
    public ResultadoDisparo obtenerResultadoDisparo() {
        return null;
    }

    @Override
    public EstadoNave obtenerEstadoNaveImpactada() {
        return null;
    }

    @Override
    public String obtenerTipoNaveImpactada() {
        return null;
    }

    @Override
    public boolean hayPosicionInvalida() {
        return false;
    }

    @Override
    public boolean hayTiempoAgotado() {
        return false;
    }

    @Override
    public boolean esCoordenadaDentroDelTablero(Coordenadas coord) {
        return validarDisparo(coord);
    }

    @Override
    public boolean hayAbandono() {
        return abandono;
    }
}
