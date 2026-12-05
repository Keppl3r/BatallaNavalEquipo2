package itson.battleship.model;

import itson.battleship.enums.ColorJugador;

/**
 * Operaciones que el controlador pide al modelo en el caso de uso Personalizar perfil.
 */
public interface IPerfil {

    void cambiarNombre(String nombre);

    /** Si el color es null se marca como invalido. */
    void seleccionarColor(ColorJugador color);

    /** true si ya hay nombre y color elegidos y el perfil quedo confirmado. */
    boolean confirmarPerfil();
}
