package itson.battleship.controller;

import itson.battleship.enums.ColorJugador;
import itson.battleship.model.IPerfil;

public class ControladorPerfil implements IControladorPerfil {

    private IPerfil perfil;
    private NavegacionPerfil navegacion;

    public ControladorPerfil(IPerfil perfil) {
        this.perfil = perfil;
    }

    public void setNavegacion(NavegacionPerfil navegacion) {
        this.navegacion = navegacion;
    }

    @Override
    public void cambiarNombre(String nombre) {
        perfil.cambiarNombre(nombre);
    }

    @Override
    public void seleccionarColor(ColorJugador color) {
        perfil.seleccionarColor(color);
    }

    @Override
    public void continuar() {
        if (perfil.confirmarPerfil() && navegacion != null) {
            navegacion.irAlLobby();
        }
    }
}
