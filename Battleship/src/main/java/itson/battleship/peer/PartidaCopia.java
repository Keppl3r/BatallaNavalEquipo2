package itson.battleship.peer;

import itson.battleship.enums.EstadoJugador;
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
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class PartidaCopia implements ICopiaPartida, IModel, Observado {

    private static final int TAMANO_TABLERO = 10;

    private Jugador jugadorLocal;
    private EstadoPartida estado;
    private String codigo;
    private List<Jugador> jugadores;
    private List<Observador> observadores;

    public PartidaCopia(Jugador jugadorLocal) {
        this.jugadorLocal = jugadorLocal;
        this.estado = EstadoPartida.ESPERANDO_JUGADOR;
        this.codigo = "";
        this.jugadores = new ArrayList<>();
        this.observadores = new ArrayList<>();
    }

    @Override
    public void actualizarCopia(DatosPartida datos) {
        estado = datos.getEstadoPartida();
        codigo = datos.getCodigo();
        jugadores = new ArrayList<>();
        for (String nombre : datos.getJugadores()) {
            Jugador jugador;
            if (nombre.equals(jugadorLocal.getNombre())) {
                jugador = jugadorLocal;
            } else {
                jugador = new Jugador(nombre, null);
            }
            if (datos.getListos().contains(nombre)) {
                jugador.setEstado(EstadoJugador.LISTO);
            }
            jugadores.add(jugador);
        }
        notificarObservadores();
    }

    @Override
    public boolean validarDisparo(Coordenadas coord) {
        return coord.getX() >= 0 && coord.getX() < TAMANO_TABLERO
                && coord.getY() >= 0 && coord.getY() < TAMANO_TABLERO;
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
            observador.actualizar();
        }
    }

    @Override
    public EstadoPartida obtenerEstadoPartida() {
        return estado;
    }

    @Override
    public String obtenerCodigo() {
        return codigo;
    }

    @Override
    public List<Jugador> obtenerJugadores() {
        return jugadores;
    }

    @Override
    public Jugador obtenerGanador() {
        return null;
    }

    @Override
    public Jugador obtenerJugadorEnTurno() {
        return null;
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
}
