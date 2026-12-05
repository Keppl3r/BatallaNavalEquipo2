package itson.battleship;

import itson.battleship.controller.ControladorPerfil;
import itson.battleship.enums.ColorJugador;
import itson.battleship.model.ConfiguracionPerfil;
import itson.battleship.model.Jugador;
import itson.battleship.model.Tablero;
import itson.battleship.view.PantallaPerfil;
import java.util.Scanner;

/**
 * Main aparte para probar el caso de uso Personalizar perfil (nombre y color, luego al lobby).
 */
public class MainPersonalizarPerfil {

    public static void main(String[] args) {
        // En la aplicacion completa este jugador ya existe (lo crea "crear o unirse a partida").
        Jugador jugador = new Jugador("Jugador", ColorJugador.AZUL, new Tablero(10, 10));

        ConfiguracionPerfil perfil = new ConfiguracionPerfil(jugador);
        ControladorPerfil controlador = new ControladorPerfil(perfil);
        Scanner scanner = new Scanner(System.in);
        PantallaPerfil pantalla = new PantallaPerfil(controlador, perfil, scanner);
        perfil.agregarObservador(pantalla);

        controlador.setNavegacion(() -> {
            // Aqui se abriria el lobby; por ahora solo se muestran los datos del perfil.
            System.out.println("Perfil listo: " + jugador.getNombre() + " (" + jugador.getColor() + ")");
            System.out.println("Entrando al lobby...");
        });

        pantalla.iniciar();
    }
}
