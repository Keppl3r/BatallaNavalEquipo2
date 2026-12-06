package itson.battleship.model;

import itson.battleship.enums.ColorJugador;

/**
 *
 * @author David Duarte - 228615
 */
public class ConfiguracionPerfil {

    public static final int MAX_NOMBRE = 12;

    private Jugador jugador;
    private boolean nombreElegido;
    private boolean colorElegido;
    private boolean nombreInvalido;
    private boolean colorInvalido;
    private boolean confirmado;

    public ConfiguracionPerfil(Jugador jugador) {
        this.jugador = jugador;
        this.nombreElegido = false;
        this.colorElegido = false;
        this.nombreInvalido = false;
        this.colorInvalido = false;
        this.confirmado = false;
    }

    public void cambiarNombre(String nombre) {
        nombreInvalido = false;
        if (confirmado) {
            return;
        }
        String limpio = "";
        if (nombre != null) {
            limpio = nombre.trim();
        }
        if (limpio.isEmpty()) {
            nombreInvalido = true;
            return;
        }
        if (limpio.length() > MAX_NOMBRE) {
            limpio = limpio.substring(0, MAX_NOMBRE);
        }
        jugador.personalizar(limpio, jugador.getColor());
        nombreElegido = true;
    }

    public void seleccionarColor(ColorJugador color) {
        colorInvalido = false;
        if (confirmado) {
            return;
        }
        if (color == null) {
            colorInvalido = true;
            return;
        }
        jugador.personalizar(jugador.getNombre(), color);
        colorElegido = true;
    }

    public boolean confirmarPerfil() {
        if (!nombreElegido || !colorElegido) {
            return false;
        }
        confirmado = true;
        return true;
    }

    public boolean haElegidoNombre() {
        return nombreElegido;
    }

    public boolean haElegidoColor() {
        return colorElegido;
    }

    public boolean hayNombreInvalido() {
        return nombreInvalido;
    }

    public boolean hayColorInvalido() {
        return colorInvalido;
    }

    public boolean estaConfirmado() {
        return confirmado;
    }
}
