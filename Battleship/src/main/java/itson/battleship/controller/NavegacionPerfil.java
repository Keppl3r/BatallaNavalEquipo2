package itson.battleship.controller;

/**
 * Hacia donde sigue la aplicacion cuando termina el caso de uso Personalizar perfil.
 */
public interface NavegacionPerfil {

    /** El jugador ya eligio nombre y color: sigue directo al lobby. */
    void irAlLobby();
}
