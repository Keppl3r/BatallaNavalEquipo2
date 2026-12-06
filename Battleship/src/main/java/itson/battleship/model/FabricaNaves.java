package itson.battleship.model;

import itson.battleship.enums.OrientacionNave;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class FabricaNaves {

    private FabricaNaves() {
    }

    public static Nave crearNave(String tipo, OrientacionNave orientacion) {
        switch (tipo) {
            case "PortaAviones":
                return new PortaAviones(orientacion);
            case "Crucero":
                return new Crucero(orientacion);
            case "Submarino":
                return new Submarino(orientacion);
            default:
                return new Barco(orientacion);
        }
    }
}
