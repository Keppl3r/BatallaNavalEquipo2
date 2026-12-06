package itson.battleship.dto;

import itson.battleship.enums.OrientacionNave;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class NaveColocada {

    private String tipo;
    private OrientacionNave orientacion;
    private int x;
    private int y;

    public NaveColocada(String tipo, OrientacionNave orientacion, int x, int y) {
        this.tipo = tipo;
        this.orientacion = orientacion;
        this.x = x;
        this.y = y;
    }

    public String getTipo() {
        return tipo;
    }

    public OrientacionNave getOrientacion() {
        return orientacion;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
