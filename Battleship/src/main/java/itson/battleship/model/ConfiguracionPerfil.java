package itson.battleship.model;

import itson.battleship.enums.ColorJugador;
import itson.battleship.observer.Observado;
import itson.battleship.observer.Observador;
import java.util.ArrayList;
import java.util.List;

/**
 * Caso de uso Personalizar perfil: despues de crear o unirse a una partida, el jugador
 * elige su nombre y su color (4 opciones) y pasa directo al lobby.
 */
public class ConfiguracionPerfil implements IPerfil, IModeloPerfil, Observado {

    public static final int MAX_NOMBRE = 12;

    private Jugador jugador;
    private boolean nombreElegido;
    private boolean colorElegido;
    private boolean nombreInvalido;
    private boolean colorInvalido;
    private boolean confirmado;
    private List<Observador> observadores;

    public ConfiguracionPerfil(Jugador jugador) {
        this.jugador = jugador;
        this.observadores = new ArrayList<>();
    }

    @Override
    public void cambiarNombre(String nombre) {
        nombreInvalido = false;
        if (confirmado) {
            return;
        }
        String limpio = nombre == null ? "" : nombre.trim();
        if (limpio.isEmpty()) {
            nombreInvalido = true;
        } else {
            if (limpio.length() > MAX_NOMBRE) {
                limpio = limpio.substring(0, MAX_NOMBRE);
            }
            jugador.personalizar(limpio, jugador.getColor());
            nombreElegido = true;
        }
        notificarObservadores();
    }

    @Override
    public void seleccionarColor(ColorJugador color) {
        colorInvalido = false;
        if (confirmado) {
            return;
        }
        if (color == null) {
            colorInvalido = true;
        } else {
            jugador.personalizar(jugador.getNombre(), color);
            colorElegido = true;
        }
        notificarObservadores();
    }

    @Override
    public boolean confirmarPerfil() {
        if (!nombreElegido || !colorElegido) {
            return false;
        }
        confirmado = true;
        return true;
    }

    @Override
    public String obtenerNombreJugador() {
        return jugador.getNombre();
    }

    @Override
    public ColorJugador obtenerColor() {
        return jugador.getColor();
    }

    @Override
    public boolean haElegidoNombre() {
        return nombreElegido;
    }

    @Override
    public boolean haElegidoColor() {
        return colorElegido;
    }

    @Override
    public boolean hayNombreInvalido() {
        return nombreInvalido;
    }

    @Override
    public boolean hayColorInvalido() {
        return colorInvalido;
    }

    @Override
    public boolean estaConfirmado() {
        return confirmado;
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
        for (Observador observador : new ArrayList<>(observadores)) {
            observador.actualizarPantalla();
        }
    }
}
