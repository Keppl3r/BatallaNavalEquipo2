package itson.battleship.view;

import itson.battleship.controller.IControlador;
import itson.battleship.enums.EstadoJugador;
import itson.battleship.enums.EstadoPartida;
import itson.battleship.model.IModel;
import itson.battleship.model.Jugador;
import itson.battleship.observer.Observador;
import itson.battleship.view.componentes.BotonRedondeado;
import itson.battleship.view.componentes.Estilos;
import itson.battleship.view.componentes.FilaJugador;
import itson.battleship.view.componentes.VentanaAviso;
import itson.battleship.view.componentes.VentanaConfirmacion;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 *          Luis Francisco Salido Varela - 187523
 *          Jonatan Josue Castelo Peraza - 107624
 */
public class PantallaLobby extends JFrame implements Observador {

    private static final Color BOTON_APAGADO = new Color(10, 10, 10);
    private static final Color TEXTO_APAGADO = new Color(89, 89, 89);

    private IConectorPeer conectorPeer;
    private IControlador controlador;
    private IModel modelo;
    private Jugador jugador;
    private PantallaColocarNaves pantallaColocarNaves;
    private boolean partidaIniciada;
    private boolean abandonoMostrado;

    private JLabel lblCodigo;
    private FilaJugador filaHost;
    private FilaJugador filaRival;
    private BotonRedondeado btnIniciar;
    private BotonRedondeado btnIniciarApagado;
    private BotonRedondeado btnListo;

    public PantallaLobby(IControlador controlador, IModel modelo, Jugador jugador) {
        this.controlador = controlador;
        this.modelo = modelo;
        this.jugador = jugador;
        this.partidaIniciada = false;
        this.abandonoMostrado = false;
        initComponents();
    }

    private void initComponents() {
        setTitle("Battleship - Lobby");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                hacerClicEnAbandonar();
            }
        });
        setResizable(false);

        JPanel fondo = new JPanel();
        fondo.setLayout(null);
        fondo.setBackground(Estilos.FONDO);
        fondo.setPreferredSize(new Dimension(Estilos.ANCHO, Estilos.ALTO));
        setContentPane(fondo);

        JLabel lblTitulo = new JLabel("LOBBY");
        lblTitulo.setFont(Estilos.fuente(36f));
        lblTitulo.setForeground(Estilos.TEXTO);
        lblTitulo.setBounds(55, 36, 200, 54);
        fondo.add(lblTitulo);

        lblCodigo = new JLabel(" ");
        lblCodigo.setFont(Estilos.fuente(20f));
        lblCodigo.setForeground(Estilos.TEXTO);
        lblCodigo.setHorizontalAlignment(JLabel.RIGHT);
        lblCodigo.setBounds(415, 56, 308, 34);
        lblCodigo.setBorder(new EmptyBorder(0, 0, 0, 8));
        fondo.add(lblCodigo);

        JLabel lblJugador = new JLabel("JUGADOR", JLabel.CENTER);
        lblJugador.setFont(Estilos.fuente(20f));
        lblJugador.setForeground(Estilos.TEXTO);
        lblJugador.setBounds(297, 152, 200, 30);
        fondo.add(lblJugador);

        filaHost = new FilaJugador();
        filaHost.setBounds(27, 194, 737, 89);
        fondo.add(filaHost);

        filaRival = new FilaJugador();
        filaRival.setBounds(27, 299, 737, 89);
        fondo.add(filaRival);

        BotonRedondeado btnAbandonar = new BotonRedondeado("ABANDONAR", Estilos.BOTON_ROJO);
        btnAbandonar.setBounds(71, 456, 229, 57);
        btnAbandonar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hacerClicEnAbandonar();
            }
        });
        fondo.add(btnAbandonar);

        btnIniciar = new BotonRedondeado("INICIAR PARTIDA", Estilos.BOTON_GRIS);
        btnIniciar.setBounds(453, 450, 286, 60);
        btnIniciar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hacerClicEnIniciarPartida();
            }
        });
        fondo.add(btnIniciar);

        btnIniciarApagado = new BotonRedondeado("INICIAR PARTIDA", BOTON_APAGADO);
        btnIniciarApagado.setForeground(TEXTO_APAGADO);
        btnIniciarApagado.setBounds(453, 450, 286, 60);
        btnIniciarApagado.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hacerClicEnIniciarPartida();
            }
        });
        fondo.add(btnIniciarApagado);

        btnListo = new BotonRedondeado("LISTO", Estilos.BOTON_GRIS);
        btnListo.setBounds(564, 450, 175, 60);
        btnListo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hacerClicEnListo();
            }
        });
        fondo.add(btnListo);

        btnIniciar.setVisible(false);
        btnIniciarApagado.setVisible(false);
        btnListo.setVisible(false);
        pack();
    }

    public void setPantallaColocarNaves(PantallaColocarNaves pantallaColocarNaves) {
        this.pantallaColocarNaves = pantallaColocarNaves;
    }

    public void iniciar() {
        mostrarLobby();
        setVisible(true);
    }

    public void hacerClicEnListo() {
        btnListo.setEnabled(false);
        btnListo.setForeground(TEXTO_APAGADO);
        controlador.marcarListo(jugador);
    }

    public void hacerClicEnIniciarPartida() {
        List<Jugador> jugadores = modelo.obtenerJugadores();
        if (!botonHabilitado(jugadores)) {
            mostrarAviso();
            return;
        }
        controlador.iniciarPartida();
    }

    public void hacerClicEnAbandonar() {
        if (modelo.obtenerEstadoPartida() == EstadoPartida.FINALIZADA) {
            volverAlMenu();
            return;
        }
        VentanaConfirmacion confirmacion = new VentanaConfirmacion(this, "Salir del lobby",
                "Si abandonas, saldras del lobby. Seguro?", "ABANDONAR");
        confirmacion.setLocationRelativeTo(this);
        confirmacion.mostrar();
        if (confirmacion.fueAceptada()) {
            controlador.abandonarPartida(jugador);
        }
    }

    @Override
    public void actualizar() {
        if (partidaIniciada) {
            return;
        }
        if (mostrarAbandono()) {
            return;
        }
        if (modelo.obtenerEstadoPartida() == EstadoPartida.ESPERANDO_TABLEROS) {
            partidaIniciada = true;
            mostrarColocarNaves();
        } else {
            mostrarLobby();
        }
    }

    private void mostrarColocarNaves() {
        if (pantallaColocarNaves != null) {
            pantallaColocarNaves.setLocation(getLocation());
            pantallaColocarNaves.setVisible(true);
        }
        setVisible(false);
    }

    private void mostrarLobby() {
        lblCodigo.setText(modelo.obtenerCodigo());
        List<Jugador> jugadores = modelo.obtenerJugadores();

        if (jugadores.isEmpty()) {
            filaHost.mostrarVacia();
        } else {
            Jugador host = jugadores.get(0);
            filaHost.mostrarJugador("HOST: " + host.getNombre(), host.getEstado() == EstadoJugador.LISTO);
        }
        if (jugadores.size() < 2) {
            filaRival.mostrarVacia();
        } else {
            Jugador rival = jugadores.get(1);
            filaRival.mostrarJugador(rival.getNombre(), rival.getEstado() == EstadoJugador.LISTO);
        }

        if (esHost(jugadores)) {
            boolean habilitado = botonHabilitado(jugadores);
            btnIniciar.setVisible(habilitado);
            btnIniciarApagado.setVisible(!habilitado);
            btnListo.setVisible(false);
        } else {
            btnIniciar.setVisible(false);
            btnIniciarApagado.setVisible(false);
            btnListo.setVisible(true);
            if (jugador.getEstado() == EstadoJugador.LISTO) {
                btnListo.setEnabled(false);
                btnListo.setForeground(TEXTO_APAGADO);
            }
        }
    }

    private void mostrarAviso() {
        VentanaAviso aviso = new VentanaAviso(this, "Aun no puedes iniciar",
                "El rival debe presionar Listo para poder iniciar.");
        aviso.mostrar();
    }

    private boolean esHost(List<Jugador> jugadores) {
        return !jugadores.isEmpty() && jugadores.get(0) == jugador;
    }

    private boolean botonHabilitado(List<Jugador> jugadores) {
        if (jugadores.size() < 2) {
            return false;
        }
        for (Jugador j : jugadores) {
            if (j.getEstado() != EstadoJugador.LISTO) {
                return false;
            }
        }
        return true;
    }

    private boolean mostrarAbandono() {
        if (!modelo.hayAbandono() || !isVisible() || abandonoMostrado) {
            return false;
        }
        abandonoMostrado = true;
        if (jugador.getEstado() == EstadoJugador.ABANDONADO) {
            volverAlMenuDespues();
        } else {
            mostrarAvisoFinal("Aviso", "Tu rival abandono la partida.");
        }
        return true;
    }

    private void mostrarAvisoFinal(final String titulo, final String mensaje) {
        final JFrame ventana = this;
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                VentanaAviso aviso = new VentanaAviso(ventana, titulo, mensaje, "VOLVER AL MENU");
                aviso.setLocationRelativeTo(ventana);
                aviso.mostrar();
                if (aviso.fueAceptada()) {
                    volverAlMenu();
                }
            }
        });
    }

    public void setConectorPeer(IConectorPeer conectorPeer) {
        this.conectorPeer = conectorPeer;
    }

    private void volverAlMenu() {
        if (conectorPeer == null) {
            dispose();
            System.exit(0);
            return;
        }
        conectorPeer.volverAlMenu();
    }

    private void volverAlMenuDespues() {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                volverAlMenu();
            }
        });
    }
}
