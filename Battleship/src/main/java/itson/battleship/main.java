package itson.battleship;

import itson.battleship.controller.ControladorJuego;
import itson.battleship.controller.IControlador;
import itson.battleship.enums.EstadoJugador;
import itson.battleship.model.IModel;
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
import itson.battleship.observer.Observado;
import itson.battleship.peer.ControladorPeer;
import itson.battleship.peer.PartidaCopia;
import itson.battleship.proxy.ProxyPeer;
import itson.battleship.view.PantallaColocarNaves;
import itson.battleship.view.PantallaLobby;
import itson.battleship.view.PantallaPersonalizarFlota;
import itson.battleship.view.PantallaPrincipal;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class main {

    private static final String NOMBRE_HOST = "Jugador 1";
    private static final String NOMBRE_RIVAL = "Jugador 2";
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
        int opcion = JOptionPane.showOptionDialog(null, "Como quieres entrar a la partida?", "Battleship",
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
        final Jugador host = new Jugador(NOMBRE_HOST, null);
        final Jugador rival = new Jugador(NOMBRE_RIVAL, null);
        host.setEstado(EstadoJugador.LISTO);
        final Partida partida = new Partida("Batalla Naval", CODIGO, host, rival, 30);

        JOptionPane panelEspera = new JOptionPane("Esperando a que el rival se conecte...\nTu IP es: "
                + DireccionLocal.obtenerIp(), JOptionPane.INFORMATION_MESSAGE, JOptionPane.DEFAULT_OPTION,
                null, new Object[]{});
        final JDialog espera = panelEspera.createDialog("Battleship");
        espera.setModal(false);
        espera.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
        espera.setVisible(true);

        EsperaConexion esperaConexion = new EsperaConexion(DireccionLocal.PUERTO, new IAvisoConexion() {
            @Override
            public void conexionLista(Conexion conexion) {
                espera.dispose();
                mostrarJuegoHost(partida, host, rival, conexion);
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

    private static void mostrarJuegoHost(Partida partida, Jugador host, Jugador rival, Conexion conexion) {
        Serializador serializador = new Serializador();
        Emisor emisor = new Emisor(serializador, conexion);
        ProxyPeer proxy = new ProxyPeer(emisor, rival);
        final ControladorJuego controlador = new ControladorJuego(partida, proxy);
        proxy.setControlador(controlador);

        Receptor receptor = new Receptor(conexion, serializador);
        ReceptorEnInterfaz enInterfaz = new ReceptorEnInterfaz(proxy, proxy);
        receptor.setReceptorIntencion(enInterfaz);
        receptor.setAvisoDesconexion(enInterfaz);

        PantallaPersonalizarFlota perfil = crearPantallas(controlador, partida, partida, host);
        perfil.setIp(DireccionLocal.obtenerIp());

        Timer revisarTiempo = new Timer(500, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controlador.revisarTiempo();
            }
        });
        revisarTiempo.start();

        perfil.setLocationRelativeTo(null);
        perfil.iniciar();
        proxy.enviarResultado(partida.obtenerDatos());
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
                    + "1. El host ya este esperando\n2. La IP sea correcta: " + ip.trim()
                    + "\n3. Esten en la misma red", "Error de conexion", JOptionPane.ERROR_MESSAGE);
            iniciarRival();
            return;
        }

        Jugador rival = new Jugador(NOMBRE_RIVAL, null);
        PartidaCopia copia = new PartidaCopia(rival);
        Serializador serializador = new Serializador();
        Emisor emisor = new Emisor(serializador, conexion);
        ControladorPeer controladorPeer = new ControladorPeer(copia, emisor);

        Receptor receptor = new Receptor(conexion, serializador);
        ReceptorEnInterfaz enInterfaz = new ReceptorEnInterfaz(controladorPeer, controladorPeer);
        receptor.setReceptorCopia(enInterfaz);
        receptor.setAvisoDesconexion(enInterfaz);

        PantallaPersonalizarFlota perfil = crearPantallas(controladorPeer, copia, copia, rival);

        perfil.setLocationRelativeTo(null);
        perfil.iniciar();
        receptor.iniciar();
    }

    private static PantallaPersonalizarFlota crearPantallas(IControlador controlador, IModel modelo,
            Observado observado, Jugador jugador) {
        PantallaPersonalizarFlota perfil = new PantallaPersonalizarFlota(controlador, modelo, jugador);
        PantallaLobby lobby = new PantallaLobby(controlador, modelo, jugador);
        PantallaColocarNaves colocarNaves = new PantallaColocarNaves(controlador, modelo, jugador);
        PantallaPrincipal principal = new PantallaPrincipal(controlador, modelo, jugador);

        perfil.setPantallaLobby(lobby);
        lobby.setPantallaColocarNaves(colocarNaves);
        colocarNaves.setPantallaPrincipal(principal);

        observado.agregarObservador(perfil);
        observado.agregarObservador(lobby);
        observado.agregarObservador(colocarNaves);
        observado.agregarObservador(principal);
        return perfil;
    }
}
