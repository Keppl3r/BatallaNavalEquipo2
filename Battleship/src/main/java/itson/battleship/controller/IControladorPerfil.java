package itson.battleship.controller;

import itson.battleship.enums.ColorJugador;

/**
 * Eventos que la pantalla Personalizar perfil le avisa al controlador.
 */
public interface IControladorPerfil {

    void cambiarNombre(String nombre);

    void seleccionarColor(ColorJugador color);

    /** Si el perfil esta completo, sigue directo al lobby. */
    void continuar();
}
