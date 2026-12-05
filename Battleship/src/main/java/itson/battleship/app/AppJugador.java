package itson.battleship.app;

import itson.battleship.controller.ControladorJuego;
import itson.battleship.controller.IControlador;
import itson.battleship.enums.ColorJugador;
import itson.battleship.model.Jugador;
import itson.battleship.model.Partida;
import itson.battleship.model.Tablero;
import itson.battleship.network.Conexion;
import itson.battleship.network.DireccionLocal;
import itson.battleship.network.Emisor;
import itson.battleship.network.IReceptorCopia;
import itson.battleship.network.IReceptorIntencion;
import itson.battleship.network.Mensaje;
import itson.battleship.network.Receptor;
import itson.battleship.network.Serializador;
import itson.battleship.observer.Observador;
import itson.battleship.peer.ControladorPeer;
import itson.battleship.peer.PartidaCopia;
import itson.battleship.proxy.ProxyPeer;
import itson.battleship.view.IConectorPeer;
import itson.battleship.view.PantallaMenu;
import itson.battleship.view.PantallaPersonalizarFlota;
import itson.battleship.view.PantallaUnirsePartida;
import java.io.IOException;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/**
 *
 * @author Jonatan Josue Castelo Peraza - 107624
 */
public class AppJugador implements Observador, IConectorPeer {

    private Partida partida;
    private IControlador controlador;
    private Jugador host;
    private PantallaMenu menu;
    private boolean servidorIniciado;

    public AppJugador() {
        partida = new Partida("Batalla Naval", 30);
        controlador = new ControladorJuego(partida);
        host = new Jugador("Jugador 1", ColorJugador.AZUL, new Tablero(10, 10));
        servidorIniciado = false;

        menu = new PantallaMenu(controlador, partida, host);
        PantallaPersonalizarFlota personalizarHost = new PantallaPersonalizarFlota(partida, host);
        personalizarHost.setIp(DireccionLocal.obtenerIp());
        menu.setPantallaPersonalizar(personalizarHost);
        menu.setConectorPeer(this);

        partida.agregarObservador(this);
        partida.agregarObservador(menu);
    }

    public void iniciar() {
        menu.setLocationRelativeTo(null);
        menu.setVisible(true);
    }

    @Override
    public void actualizar() {
        if (!servidorIniciado && partida.obtenerJugadores().contains(host)) {
            servidorIniciado = true;
            iniciarServidor();
        }
    }

    private void iniciarServidor() {
        Thread hilo = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    Conexion conexion = Conexion.esperarPeer(DireccionLocal.PUERTO);
                    Serializador serializador = new Serializador();
                    Emisor emisor = new Emisor(serializador, conexion);
                    final ProxyPeer proxy = new ProxyPeer(emisor, partida);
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
                    SwingUtilities.invokeLater(new Runnable() {
                        @Override
                        public void run() {
                            partida.agregarObservador(proxy);
                        }
                    });
                    receptor.iniciar();
                } catch (IOException e) {
                    System.out.println("No se pudo abrir el puerto " + DireccionLocal.PUERTO + ": " + e.getMessage());
                    SwingUtilities.invokeLater(new Runnable() {
                        @Override
                        public void run() {
                            JOptionPane.showMessageDialog(menu, "No se pudo abrir el puerto " + DireccionLocal.PUERTO
                                    + ". Revisa que no haya otra partida creada en esta computadora.",
                                    "Error de conexion", JOptionPane.ERROR_MESSAGE);
                        }
                    });
                }
            }
        }, "servidor-host");
        hilo.setDaemon(true);
        hilo.start();
    }

    @Override
    public boolean conectarConHost(String ip) {
        Conexion conexion;
        try {
            conexion = Conexion.conectarAHost(ip, DireccionLocal.PUERTO);
        } catch (IOException e) {
            return false;
        }

        Jugador rival = new Jugador("Jugador 2", ColorJugador.ROJO, new Tablero(10, 10));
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

        PantallaUnirsePartida unirse = new PantallaUnirsePartida(controladorPeer, copia, rival);
        PantallaPersonalizarFlota personalizarRival = new PantallaPersonalizarFlota(copia, rival);
        unirse.setPantallaMenu(menu);
        unirse.setPantallaPersonalizar(personalizarRival);
        copia.agregarObservador(unirse);
        menu.setPantallaUnirse(unirse);

        receptor.iniciar();
        return true;
    }
}
