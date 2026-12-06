package itson.battleship.model;

import itson.battleship.enums.ColorJugador;
import itson.battleship.enums.EstadoJugador;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 *          Kevin Adrian Mendoza Moreno - 215752
 */
public class Jugador {

    private static final int TAMANO_TABLERO = 10;

    private String nombre;
    private EstadoJugador estado;
    private ColorJugador color;
    private Tablero tablero;

    public Jugador(String nombre, ColorJugador color, Tablero tablero) {
        this.nombre = nombre;
        this.color = color;
        this.tablero = tablero;
        this.estado = EstadoJugador.CONFIGURANDO;
    }

    public Jugador(String nombre, ColorJugador color) {
        this.nombre = nombre;
        this.color = color;
        this.tablero = new Tablero(TAMANO_TABLERO, TAMANO_TABLERO);
        this.estado = EstadoJugador.CONFIGURANDO;
    }

    public void personalizar(String nombre, ColorJugador color) {
        this.nombre = nombre;
        this.color = color;
    }

    public boolean confirmarTablero() {
        if (!tablero.confirmar()) {
            return false;
        }
        estado = EstadoJugador.LISTO;
        return true;
    }

    public void abandonar() {
        estado = EstadoJugador.ABANDONADO;
    }

    public void marcarListo() {
        estado = EstadoJugador.LISTO;
    }

    public boolean estaListo() {
        return estado == EstadoJugador.LISTO;
    }

    public void setEstado(EstadoJugador estado) {
        this.estado = estado;
    }

    public String getNombre() {
        return nombre;
    }

    public ColorJugador getColor() {
        return color;
    }

    public EstadoJugador getEstado() {
        return estado;
    }

    public Tablero getTablero() {
        return tablero;
    }
}
