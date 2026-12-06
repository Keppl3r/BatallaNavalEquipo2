package itson.battleship.network;

import java.io.IOException;
import java.net.ServerSocket;
import javax.swing.SwingUtilities;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 *          Jonatan Josue Castelo Peraza - 107624
 */
public class EsperaConexion {

    private int puerto;
    private IAvisoConexion aviso;
    private ServerSocket servidor;
    private volatile boolean cancelada;

    public EsperaConexion(int puerto, IAvisoConexion aviso) {
        this.puerto = puerto;
        this.aviso = aviso;
        this.cancelada = false;
    }

    public void cancelar() {
        cancelada = true;
        if (servidor == null) {
            return;
        }
        try {
            servidor.close();
        } catch (IOException e) {
            System.out.println("[red] El puerto ya estaba cerrado.");
        }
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
            servidor = new ServerSocket(puerto);
            if (cancelada) {
                servidor.close();
                return;
            }
            final Conexion conexion = Conexion.esperarPeer(servidor);
            servidor.close();
            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run() {
                    aviso.conexionLista(conexion);
                }
            });
        } catch (IOException e) {
            if (cancelada) {
                return;
            }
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
