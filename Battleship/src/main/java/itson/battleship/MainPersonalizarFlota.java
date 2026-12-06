package itson.battleship;

import itson.battleship.controller.ControladorJuego;
import itson.battleship.enums.EstadoJugador;
import itson.battleship.model.Jugador;
import itson.battleship.model.Partida;
import itson.battleship.network.Conexion;
import itson.battleship.network.DireccionLocal;
import itson.battleship.network.Emisor;
import itson.battleship.network.EsperaConexion;
import itson.battleship.network.IAvisoConexion;
import itson.battleship.network.Receptor;
import itson.battleship.network.ReceptorEnInterfaz;
import itson.battleship.network.Serializador;
import itson.battleship.peer.ControladorPeer;
import itson.battleship.peer.PartidaCopia;
import itson.battleship.proxy.ProxyPeer;
import itson.battleship.view.PantallaColocarNaves;
import itson.battleship.view.PantallaLobby;
import itson.battleship.view.PantallaPersonalizarFlota;
import java.io.IOException;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/**
 *
 * @author David Duarte - 228615
 */
public class MainPersonalizarFlota {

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
        int opcion = JOptionPane.showOptionDialog(null, "Como quieres entrar a la partida?", "Personalizar flota",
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
        final Jugador host = new Jugador("Jugador 1", null);
        final Jugador rival = new Jugador("Jugador 2", null);
        host.setEstado(EstadoJugador.LISTO);
        final Partida partida = new Partida("Batalla Naval", CODIGO, host, rival, 30);

        JOptionPane panelEspera = new JOptionPane("Esperando a que el rival se conecte...\nTu IP es: "
                + DireccionLocal.obtenerIp(), JOptionPane.INFORMATION_MESSAGE, JOptionPane.DEFAULT_OPTION,
                null, new Object[]{});
        final JDialog espera = panelEspera.createDialog("Personalizar flota");
        espera.setModal(false);
        espera.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
        espera.setVisible(true);

        EsperaConexion esperaConexion = new EsperaConexion(DireccionLocal.PUERTO, new IAvisoConexion() {
            @Override
            public void conexionLista(Conexion conexion) {
                espera.dispose();
                mostrarPerfilHost(partida, host, rival, conexion);
            }

            @Override
            public void conexionFallida(String motivo) {
                espera.dispose();
                JOptionPane.showMessageDialog(null, motivo, "Error de conexion", JOptionPane.ERROR_MESSAGE);
                System.exit(0);
            }
        });
        esperaConexion.iniciar();
    }

    private static void mostrarPerfilHost(Partida partida, Jugador host, Jugador rival, Conexion conexion) {
        Serializador serializador = new Serializador();
        Emisor emisor = new Emisor(serializador, conexion);
        ProxyPeer proxy = new ProxyPeer(emisor, rival);
        ControladorJuego controlador = new ControladorJuego(partida, proxy);
        proxy.setControlador(controlador);

        Receptor receptor = new Receptor(conexion, serializador);
        receptor.setReceptorIntencion(new ReceptorEnInterfaz(proxy));

        PantallaPersonalizarFlota perfil = new PantallaPersonalizarFlota(controlador, partida, host);
        perfil.setIp(DireccionLocal.obtenerIp());
        PantallaLobby lobby = new PantallaLobby(controlador, partida, host);
        lobby.setPantallaColocarNaves(new PantallaColocarNaves(controlador, partida, host));
        perfil.setPantallaLobby(lobby);
        partida.agregarObservador(perfil);
        partida.agregarObservador(lobby);

        proxy.enviarResultado(partida.obtenerDatos());
        receptor.iniciar();
        perfil.setLocationRelativeTo(null);
        perfil.iniciar();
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
                    + "1. El host ya este esperando\n2. La IP sea correcta: " + ip.trim()
                    + "\n3. Esten en la misma red", "Error de conexion", JOptionPane.ERROR_MESSAGE);
            iniciarRival();
            return;
        }

        Jugador rival = new Jugador("Jugador 2", null);
        PartidaCopia copia = new PartidaCopia(rival);
        Serializador serializador = new Serializador();
        Emisor emisor = new Emisor(serializador, conexion);
        ControladorPeer controladorPeer = new ControladorPeer(copia, emisor);

        Receptor receptor = new Receptor(conexion, serializador);
        receptor.setReceptorCopia(new ReceptorEnInterfaz(controladorPeer));

        PantallaPersonalizarFlota perfil = new PantallaPersonalizarFlota(controladorPeer, copia, rival);
        PantallaLobby lobby = new PantallaLobby(controladorPeer, copia, rival);
        lobby.setPantallaColocarNaves(new PantallaColocarNaves(controladorPeer, copia, rival));
        perfil.setPantallaLobby(lobby);
        copia.agregarObservador(perfil);
        copia.agregarObservador(lobby);

        receptor.iniciar();
        perfil.setLocationRelativeTo(null);
        perfil.iniciar();
    }
}
