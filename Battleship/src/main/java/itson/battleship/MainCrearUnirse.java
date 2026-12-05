package itson.battleship;

import itson.battleship.app.AppJugador;
import javax.swing.SwingUtilities;

/**
 *
 * @author
 */
public class MainCrearUnirse {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                AppJugador app = new AppJugador();
                app.iniciar();
            }
        });
    }
}
