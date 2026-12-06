package itson.battleship;

import itson.battleship.controller.ControladorJuego;
import itson.battleship.controller.IControlador;
import itson.battleship.enums.ColorJugador;
import itson.battleship.enums.EstadoJugador;
import itson.battleship.model.Jugador;
import itson.battleship.model.Partida;
import itson.battleship.network.Conexion;
import itson.battleship.network.DatosPartida;
import itson.battleship.network.DireccionLocal;
import itson.battleship.network.Emisor;
import itson.battleship.network.IReceptorCopia;
import itson.battleship.network.IReceptorIntencion;
import itson.battleship.network.Mensaje;
import itson.battleship.network.Receptor;
import itson.battleship.network.Serializador;
import itson.battleship.peer.ControladorPeer;
import itson.battleship.peer.PartidaCopia;
import itson.battleship.proxy.ProxyPeer;
import itson.battleship.view.PantallaColocarNaves;
import itson.battleship.view.PantallaLobby;
import java.io.IOException;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class MainIniciarPartida {

    private static final String NOMBRE_HOST = "rodri";
    private static final String NOMBRE_RIVAL = "ana";
    private static final String CODIGO = "7T2PU";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                elegirRol();
            }
        });
    }

    private static void elegirRol() {
        Object[] opciones = {"Host", "Rival"};
        int opcion = JOptionPane.showOptionDialog(null, "Como quieres entrar al lobby?", "Iniciar partida",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);
        if (opcion == 0) {
            iniciarHost();
        } else if (opcion == 1) {
            iniciarRival();
        } else {
            System.exit(0);
        }
    }

    private static void iniciarHost() {
        final Jugador host = new Jugador(NOMBRE_HOST, ColorJugador.AZUL);
        final Jugador rival = new Jugador(NOMBRE_RIVAL, ColorJugador.ROJO);
        host.setEstado(EstadoJugador.LISTO);
        final Partida partida = new Partida("Batalla Naval", CODIGO, host, rival, 30);

        JOptionPane panelEspera = new JOptionPane("Esperando a que el rival se conecte...\nTu IP es: "
                + DireccionLocal.obtenerIp(), JOptionPane.INFORMATION_MESSAGE, JOptionPane.DEFAULT_OPTION,
                null, new Object[]{});
        final JDialog espera = panelEspera.createDialog("Iniciar partida");
        espera.setModal(false);
        espera.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
        espera.setVisible(true);

        Thread hilo = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    final Conexion conexion = Conexion.esperarPeer(DireccionLocal.PUERTO);
                    SwingUtilities.invokeLater(new Runnable() {
                        @Override
                        public void run() {
                            espera.dispose();
                            mostrarLobbyHost(partida, host, rival, conexion);
                        }
                    });
                } catch (IOException e) {
                    SwingUtilities.invokeLater(new Runnable() {
                        @Override
                        public void run() {
                            espera.dispose();
                            JOptionPane.showMessageDialog(null, "No se pudo abrir el puerto " + DireccionLocal.PUERTO
                                    + ". Revisa que no haya otro host abierto en esta computadora.",
                                    "Error de conexion", JOptionPane.ERROR_MESSAGE);
                            System.exit(0);
                        }
                    });
                }
            }
        }, "servidor-host");
        hilo.setDaemon(true);
        hilo.start();
    }

    private static void mostrarLobbyHost(Partida partida, Jugador host, Jugador rival, Conexion conexion) {
        Serializador serializador = new Serializador();
        Emisor emisor = new Emisor(serializador, conexion);
        final ProxyPeer proxy = new ProxyPeer(emisor, rival);
        IControlador controlador = new ControladorJuego(partida, partida, proxy);
        proxy.setControlador(controlador);

        Receptor receptor = new Receptor(conexion, serializador);
        receptor.setReceptorIntencion(new IReceptorIntencion() {
            @Override
            public void recibirIntencion(final Mensaje mensaje) {
                SwingUtilities.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        proxy.recibirIntencion(mensaje);
                    }
                });
            }
        });

        PantallaLobby lobby = new PantallaLobby(controlador, partida, host);
        lobby.setPantallaColocarNaves(new PantallaColocarNaves(partida, host));
        partida.agregarObservador(lobby);

        lobby.setLocationRelativeTo(null);
        lobby.iniciar();
        proxy.enviarResultado(DatosPartida.desdeModelo(partida));
        receptor.iniciar();
    }

    private static void iniciarRival() {
        String ip = JOptionPane.showInputDialog(null,
                "Ingresa la IP del host:\n(Deja 127.0.0.1 si el host esta en esta computadora)", "127.0.0.1");
        if (ip == null) {
            System.exit(0);
        }
        Conexion conexion;
        try {
            conexion = Conexion.conectarAHost(ip.trim(), DireccionLocal.PUERTO);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "No se pudo conectar con el host.\n\nRevisa que:\n"
                    + "1. El host ya este esperando en el lobby\n2. La IP sea correcta: " + ip.trim()
                    + "\n3. Esten en la misma red", "Error de conexion", JOptionPane.ERROR_MESSAGE);
            iniciarRival();
            return;
        }

        Jugador rival = new Jugador(NOMBRE_RIVAL, ColorJugador.ROJO);
        PartidaCopia copia = new PartidaCopia(rival);
        Serializador serializador = new Serializador();
        Emisor emisor = new Emisor(serializador, conexion);
        final ControladorPeer controladorPeer = new ControladorPeer(copia, emisor);

        Receptor receptor = new Receptor(conexion, serializador);
        receptor.setReceptorCopia(new IReceptorCopia() {
            @Override
            public void recibirCopia(final Mensaje mensaje) {
                SwingUtilities.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        controladorPeer.recibirCopia(mensaje);
                    }
                });
            }
        });

        PantallaLobby lobby = new PantallaLobby(controladorPeer, copia, rival);
        lobby.setPantallaColocarNaves(new PantallaColocarNaves(copia, rival));
        copia.agregarObservador(lobby);

        lobby.setLocationRelativeTo(null);
        lobby.iniciar();
        receptor.iniciar();
    }
}
