package itson.battleship.network;

import java.io.IOException;
import javax.swing.SwingUtilities;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class EsperaConexion {

    private int puerto;
    private IAvisoConexion aviso;

    public EsperaConexion(int puerto, IAvisoConexion aviso) {
        this.puerto = puerto;
        this.aviso = aviso;
    }

    public void iniciar() {
        Thread hilo = new Thread(new Runnable() {
            @Override
            public void run() {
                esperar();
            }
        }, "espera-conexion");
        hilo.setDaemon(true);
        hilo.start();
    }

    private void esperar() {
        try {
            final Conexion conexion = Conexion.esperarPeer(puerto);
            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run() {
                    aviso.conexionLista(conexion);
                }
            });
        } catch (IOException e) {
            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run() {
                    aviso.conexionFallida("No se pudo abrir el puerto " + puerto
                            + ". Revisa que no haya otro host abierto en esta computadora.");
                }
            });
        }
    }
}
