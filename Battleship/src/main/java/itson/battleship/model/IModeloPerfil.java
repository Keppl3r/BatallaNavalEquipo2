package itson.battleship.model;

import itson.battleship.enums.ColorJugador;

/**
 * Consultas que la vista hace al modelo en el caso de uso Personalizar perfil.
 */
public interface IModeloPerfil {

    String obtenerNombreJugador();

    ColorJugador obtenerColor();

    boolean haElegidoNombre();

    boolean haElegidoColor();

    boolean hayNombreInvalido();

    boolean hayColorInvalido();

    boolean estaConfirmado();
}
