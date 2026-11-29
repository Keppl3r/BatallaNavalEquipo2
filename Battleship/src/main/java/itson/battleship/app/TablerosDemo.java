package itson.battleship.app;

import itson.battleship.enums.OrientacionNave;
import itson.battleship.model.Barco;
import itson.battleship.model.Coordenadas;
import itson.battleship.model.Crucero;
import itson.battleship.model.PortaAviones;
import itson.battleship.model.Submarino;
import itson.battleship.model.Tablero;

/**
 * Tableros de ejemplo (los mismos de la clase main del equipo) para poder
 * ejecutar el caso de uso sin la pantalla de colocar naves.
 *
 * @author Luis Francisco Salido Varela - 187523
 */
public final class TablerosDemo {

    private TablerosDemo() {
    }

    public static Tablero tablero1() {
        Tablero tablero = new Tablero(10, 10);
        tablero.colocarNave(new PortaAviones(OrientacionNave.HORIZONTAL), new Coordenadas(0, 0));
        tablero.colocarNave(new PortaAviones(OrientacionNave.VERTICAL), new Coordenadas(9, 0));
        tablero.colocarNave(new Crucero(OrientacionNave.HORIZONTAL), new Coordenadas(0, 3));
        tablero.colocarNave(new Crucero(OrientacionNave.VERTICAL), new Coordenadas(5, 3));
        tablero.colocarNave(new Submarino(OrientacionNave.HORIZONTAL), new Coordenadas(7, 5));
        tablero.colocarNave(new Submarino(OrientacionNave.VERTICAL), new Coordenadas(0, 6));
        tablero.colocarNave(new Submarino(OrientacionNave.HORIZONTAL), new Coordenadas(2, 8));
        tablero.colocarNave(new Submarino(OrientacionNave.VERTICAL), new Coordenadas(9, 8));
        tablero.colocarNave(new Barco(OrientacionNave.HORIZONTAL), new Coordenadas(7, 2));
        tablero.colocarNave(new Barco(OrientacionNave.HORIZONTAL), new Coordenadas(3, 5));
        tablero.colocarNave(new Barco(OrientacionNave.HORIZONTAL), new Coordenadas(7, 9));
        return tablero;
    }

    public static Tablero tablero2() {
        Tablero tablero = new Tablero(10, 10);
        tablero.colocarNave(new PortaAviones(OrientacionNave.VERTICAL), new Coordenadas(0, 0));
        tablero.colocarNave(new PortaAviones(OrientacionNave.HORIZONTAL), new Coordenadas(5, 9));
        tablero.colocarNave(new Crucero(OrientacionNave.HORIZONTAL), new Coordenadas(2, 0));
        tablero.colocarNave(new Crucero(OrientacionNave.VERTICAL), new Coordenadas(9, 2));
        tablero.colocarNave(new Submarino(OrientacionNave.HORIZONTAL), new Coordenadas(4, 3));
        tablero.colocarNave(new Submarino(OrientacionNave.VERTICAL), new Coordenadas(7, 3));
        tablero.colocarNave(new Submarino(OrientacionNave.HORIZONTAL), new Coordenadas(1, 6));
        tablero.colocarNave(new Submarino(OrientacionNave.VERTICAL), new Coordenadas(4, 6));
        tablero.colocarNave(new Barco(OrientacionNave.HORIZONTAL), new Coordenadas(7, 0));
        tablero.colocarNave(new Barco(OrientacionNave.HORIZONTAL), new Coordenadas(9, 7));
        tablero.colocarNave(new Barco(OrientacionNave.HORIZONTAL), new Coordenadas(1, 9));
        return tablero;
    }
}
