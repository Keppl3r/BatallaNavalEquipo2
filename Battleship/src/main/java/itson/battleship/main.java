package itson.battleship;

import itson.battleship.controller.ControladorJuego;
import itson.battleship.controller.IControlador;
import itson.battleship.enums.EstadoJugador;
import itson.battleship.enums.EstadoPartida;
import itson.battleship.model.IModel;
import itson.battleship.model.Jugador;
import itson.battleship.model.Partida;
import itson.battleship.network.Conexion;
import itson.battleship.network.DireccionLocal;
import itson.battleship.network.Emisor;
import itson.battleship.network.EsperaConexion;
import itson.battleship.network.IAvisoConexion;
import itson.battleship.network.IAvisoDesconexion;
import itson.battleship.network.Receptor;
import itson.battleship.network.ReceptorEnInterfaz;
import itson.battleship.network.Serializador;
import itson.battleship.observer.Observado;
import itson.battleship.peer.ControladorPeer;
import itson.battleship.peer.PartidaCopia;
import itson.battleship.proxy.ProxyPeer;
import itson.battleship.view.IConectorPeer;
import itson.battleship.view.PantallaColocarNaves;
import itson.battleship.view.PantallaLobby;
import itson.battleship.view.PantallaMenu;
import itson.battleship.view.PantallaPersonalizarFlota;
import itson.battleship.view.PantallaPrincipal;
import itson.battleship.view.PantallaUnirsePartida;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 *          Jonatan Josue Castelo Peraza - 107624
 */
public class main {

    private static final String NOMBRE_HOST = "Jugador 1";
    private static final String NOMBRE_RIVAL = "Jugador 2";

    private static int sesion = 0;
    private static Conexion conexionActual;
    private static EsperaConexion esperaActual;
    private static Timer revisarTiempo;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                iniciarMenu();
            }
        });
    }

    private static void iniciarMenu() {
        sesion++;
        conexionActual = null;
        esperaActual = null;

        Jugador host = new Jugador(NOMBRE_HOST, null);
        host.setEstado(EstadoJugador.LISTO);
        Partida partida = new Partida("Batalla Naval", 30);
        final ControladorJuego controlador = new ControladorJuego(partida);

        PantallaMenu menu = new PantallaMenu(controlador, partida, host);
        Conector conector = new Conector(sesion, partida, controlador, menu);
        menu.setConectorPeer(conector);

        PantallaPersonalizarFlota perfil = crearPantallas(controlador, partida, partida, host, conector);
        perfil.setIp(DireccionLocal.obtenerIp());
        menu.setPantallaPersonalizar(perfil);
        partida.agregarObservador(menu);

        revisarTiempo = new Timer(500, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controlador.revisarTiempo();
            }
        });
        revisarTiempo.start();

        menu.setLocationRelativeTo(null);
        menu.iniciar();
    }

    private static PantallaPersonalizarFlota crearPantallas(IControlador controlador, IModel modelo,
            Observado observado, Jugador jugador, IConectorPeer conector) {
        PantallaPersonalizarFlota perfil = new PantallaPersonalizarFlota(controlador, modelo, jugador);
        PantallaLobby lobby = new PantallaLobby(controlador, modelo, jugador);
        PantallaColocarNaves colocarNaves = new PantallaColocarNaves(controlador, modelo, jugador);
        PantallaPrincipal principal = new PantallaPrincipal(controlador, modelo, jugador);

        perfil.setPantallaLobby(lobby);
        lobby.setPantallaColocarNaves(colocarNaves);
        colocarNaves.setPantallaPrincipal(principal);

        perfil.setConectorPeer(conector);
        lobby.setConectorPeer(conector);
        colocarNaves.setConectorPeer(conector);
        principal.setConectorPeer(conector);

        observado.agregarObservador(perfil);
        observado.agregarObservador(lobby);
        observado.agregarObservador(colocarNaves);
        observado.agregarObservador(principal);
        return perfil;
    }

    private static class Conector implements IConectorPeer {

        private int numero;
        private Partida partida;
        private ControladorJuego controlador;
        private PantallaMenu menu;

        public Conector(int numero, Partida partida, ControladorJuego controlador, PantallaMenu menu) {
            this.numero = numero;
            this.partida = partida;
            this.controlador = controlador;
            this.menu = menu;
        }

        @Override
        public void esperarRival() {
            esperaActual = new EsperaConexion(DireccionLocal.PUERTO, new IAvisoConexion() {
                @Override
                public void conexionLista(Conexion conexion) {
                    if (numero != sesion) {
                        conexion.cerrar();
                        return;
                    }
                    conectarRival(conexion);
                }

                @Override
                public void conexionFallida(String motivo) {
                    if (numero != sesion) {
                        return;
                    }
                    JOptionPane.showMessageDialog(null, motivo, "Error de conexion", JOptionPane.ERROR_MESSAGE);
                    volverAlMenu();
                }
            });
            esperaActual.iniciar();
        }

        private void conectarRival(Conexion conexion) {
            conexionActual = conexion;
            Serializador serializador = new Serializador();
            Emisor emisor = new Emisor(serializador, conexion);
            final ProxyPeer proxy = new ProxyPeer(emisor);
            proxy.setControlador(controlador);
            controlador.setNotificadorRival(proxy);

            Receptor receptor = new Receptor(conexion, serializador);
            ReceptorEnInterfaz enInterfaz = new ReceptorEnInterfaz(proxy, new IAvisoDesconexion() {
                @Override
                public void conexionCerrada() {
                    if (numero != sesion) {
                        return;
                    }
                    proxy.conexionCerrada();
                    if (partida.obtenerJugadores().size() < 2
                            && partida.obtenerEstadoPartida() != EstadoPartida.FINALIZADA) {
                        esperarRival();
                    }
                }
            });
            receptor.setReceptorIntencion(enInterfaz);
            receptor.setAvisoDesconexion(enInterfaz);
            receptor.iniciar();
        }

        @Override
        public boolean conectarConHost(String ip) {
            Conexion conexion;
            try {
                conexion = Conexion.conectarAHost(ip, DireccionLocal.PUERTO);
            } catch (IOException e) {
                return false;
            }
            conexionActual = conexion;

            Jugador rival = new Jugador(NOMBRE_RIVAL, null);
            PartidaCopia copia = new PartidaCopia(rival);
            Serializador serializador = new Serializador();
            Emisor emisor = new Emisor(serializador, conexion);
            final ControladorPeer controladorPeer = new ControladorPeer(copia, emisor);

            Receptor receptor = new Receptor(conexion, serializador);
            ReceptorEnInterfaz enInterfaz = new ReceptorEnInterfaz(controladorPeer, new IAvisoDesconexion() {
                @Override
                public void conexionCerrada() {
                    if (numero != sesion) {
                        return;
                    }
                    controladorPeer.conexionCerrada();
                }
            });
            receptor.setReceptorCopia(enInterfaz);
            receptor.setAvisoDesconexion(enInterfaz);

            PantallaUnirsePartida unirse = new PantallaUnirsePartida(controladorPeer, copia, rival);
            unirse.setConectorPeer(this);
            PantallaPersonalizarFlota perfil = crearPantallas(controladorPeer, copia, copia, rival, this);
            unirse.setPantallaPersonalizar(perfil);
            copia.agregarObservador(unirse);
            menu.setPantallaUnirse(unirse);

            receptor.iniciar();
            return true;
        }

        @Override
        public void volverAlMenu() {
            if (numero != sesion) {
                return;
            }
            sesion++;
            if (esperaActual != null) {
                esperaActual.cancelar();
            }
            if (conexionActual != null) {
                conexionActual.cerrar();
            }
            revisarTiempo.stop();
            for (Window ventana : Window.getWindows()) {
                ventana.dispose();
            }
            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run() {
                    iniciarMenu();
                }
            });
        }
    }
}
