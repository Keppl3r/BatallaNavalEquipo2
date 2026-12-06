package itson.battleship.view;

import itson.battleship.controller.IControlador;
import itson.battleship.enums.EstadoJugador;
import itson.battleship.enums.EstadoNave;
import itson.battleship.enums.EstadoPartida;
import itson.battleship.enums.ResultadoDisparo;
import itson.battleship.model.Coordenadas;
import itson.battleship.model.IModel;
import itson.battleship.model.Jugador;
import itson.battleship.observer.Observador;
import itson.battleship.view.componentes.BotonRedondeado;
import itson.battleship.view.componentes.EtiquetaEstado;
import itson.battleship.view.componentes.Estilos;
import itson.battleship.view.componentes.IClicCasilla;
import itson.battleship.view.componentes.PanelMarcador;
import itson.battleship.view.componentes.TableroVista;
import itson.battleship.view.componentes.VentanaAviso;
import itson.battleship.view.componentes.VentanaConfirmacion;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 *          Luis Francisco Salido Varela - 187523
 *          Jonatan Josue Castelo Peraza - 107624
 */
public class PantallaPrincipal extends JFrame implements Observador {

    private static final int ANCHO = 1291;
    private static final int ALTO = 743;
    private static final Color VERDE = new Color(32, 147, 35);
    private static final Color ROJO = new Color(220, 20, 20);
    private static final Color AMARILLO = new Color(245, 194, 17);
    private static final String LETRAS = "ABCDEFGHIJ";

    private IConectorPeer conectorPeer;
    private IControlador controlador;
    private IModel modelo;
    private Jugador jugador;
    private boolean avisoAbierto;
    private boolean finMostrado;

    private JLabel lblTiempo;
    private EtiquetaEstado etiquetaEstado;
    private TableroVista tableroPropio;
    private TableroVista tableroRival;
    private JLabel lblMensaje;
    private JLabel lblInstruccion;
    private PanelMarcador panelMarcador;

    public PantallaPrincipal(IControlador controlador, IModel modelo, Jugador jugador) {
        this.controlador = controlador;
        this.modelo = modelo;
        this.jugador = jugador;
        this.avisoAbierto = false;
        this.finMostrado = false;
        initComponents();
    }

    private void initComponents() {
        setTitle("Battleship - " + jugador.getNombre());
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
        fondo.setPreferredSize(new Dimension(ANCHO, ALTO));
        setContentPane(fondo);

        JLabel lblTitulo = new JLabel("BATTLESHIP");
        lblTitulo.setFont(Estilos.fuente(32f));
        lblTitulo.setForeground(Estilos.TEXTO);
        lblTitulo.setBounds(45, 32, 300, 52);
        fondo.add(lblTitulo);

        lblTiempo = new JLabel("00:30", JLabel.CENTER);
        lblTiempo.setFont(new Font(Font.MONOSPACED, Font.BOLD, 46));
        lblTiempo.setForeground(Estilos.TEXTO);
        lblTiempo.setBounds(520, 34, 250, 64);
        fondo.add(lblTiempo);

        etiquetaEstado = new EtiquetaEstado();
        etiquetaEstado.setBounds(1040, 54, 200, 60);
        fondo.add(etiquetaEstado);

        JLabel lblFlota = new JLabel("TU FLOTA", JLabel.CENTER);
        lblFlota.setFont(Estilos.fuente(20f));
        lblFlota.setForeground(Estilos.TEXTO);
        lblFlota.setBounds(70, 118, 390, 34);
        fondo.add(lblFlota);

        JLabel lblFlotaRival = new JLabel("FLOTA RIVAL", JLabel.CENTER);
        lblFlotaRival.setFont(Estilos.fuente(20f));
        lblFlotaRival.setForeground(ROJO);
        lblFlotaRival.setBounds(537, 118, 390, 34);
        fondo.add(lblFlotaRival);

        tableroPropio = new TableroVista(true);
        tableroPropio.setBounds(40, 160, 425, 420);
        fondo.add(tableroPropio);

        tableroRival = new TableroVista(false);
        tableroRival.setBounds(507, 160, 425, 420);
        tableroRival.setEscucha(new IClicCasilla() {
            @Override
            public void clicEnCasilla(Coordenadas coord) {
                hacerClicEnCasilla(coord);
            }
        });
        fondo.add(tableroRival);

        lblMensaje = new JLabel();
        lblMensaje.setFont(Estilos.fuente(17f));
        lblMensaje.setVerticalAlignment(JLabel.TOP);
        lblMensaje.setBounds(962, 190, 300, 120);
        fondo.add(lblMensaje);

        panelMarcador = new PanelMarcador();
        panelMarcador.setBounds(958, 337, 298, 220);
        fondo.add(panelMarcador);

        lblInstruccion = new JLabel(" ");
        lblInstruccion.setFont(Estilos.fuente(17f));
        lblInstruccion.setForeground(Estilos.TEXTO);
        lblInstruccion.setBounds(53, 590, 700, 30);
        fondo.add(lblInstruccion);

        BotonRedondeado btnAbandonar = new BotonRedondeado("ABANDONAR", Estilos.BOTON_ROJO);
        btnAbandonar.setBounds(53, 646, 231, 60);
        btnAbandonar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hacerClicEnAbandonar();
            }
        });
        fondo.add(btnAbandonar);

        Timer reloj = new Timer(250, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarTiempo();
            }
        });
        reloj.start();
        pack();
    }

    public void iniciar() {
        setTitle("Battleship - " + jugador.getNombre());
        tableroPropio.setColorNave(Estilos.colorDe(jugador.getColor()));
        mostrarPartida();
        setVisible(true);
    }

    public void hacerClicEnCasilla(Coordenadas coord) {
        if (modelo.obtenerEstadoPartida() != EstadoPartida.EN_CURSO) {
            return;
        }
        if (modelo.obtenerJugadorEnTurno() != jugador) {
            return;
        }
        controlador.seleccionarDisparo(coord);
    }

    public void hacerClicEnAbandonar() {
        if (modelo.obtenerEstadoPartida() == EstadoPartida.FINALIZADA) {
            volverAlMenu();
            return;
        }
        VentanaConfirmacion confirmacion = new VentanaConfirmacion(this, "Abandonar partida",
                "Si abandonas, tu rival gana la partida. Seguro?", "ABANDONAR");
        confirmacion.setLocationRelativeTo(this);
        confirmacion.mostrar();
        if (confirmacion.fueAceptada()) {
            controlador.abandonarPartida(jugador);
        }
    }

    @Override
    public void actualizar() {
        mostrarPartida();
        mostrarAvisos();
    }

    private void mostrarPartida() {
        if (modelo.obtenerJugadores().size() < 2) {
            lblInstruccion.setText("Esperando datos de la partida...");
            return;
        }
        Jugador oponente = obtenerOponente();
        boolean miTurno = modelo.obtenerJugadorEnTurno() == jugador;
        boolean enCurso = modelo.obtenerEstadoPartida() == EstadoPartida.EN_CURSO;

        tableroPropio.mostrar(modelo.obtenerTablero(jugador), false);
        tableroRival.mostrar(modelo.obtenerTablero(oponente), enCurso && !miTurno);
        panelMarcador.mostrar(modelo.obtenerMarcador(jugador), modelo.obtenerMarcador(oponente));
        mostrarTurno(oponente, miTurno, enCurso);
        mostrarDisparo(oponente);
        mostrarTiempo();
    }

    private void mostrarTurno(Jugador oponente, boolean miTurno, boolean enCurso) {
        if (!enCurso) {
            etiquetaEstado.mostrar("FIN DE PARTIDA", Estilos.BORDE_VENTANA);
            lblInstruccion.setText("La partida termino.");
            lblInstruccion.setForeground(Estilos.TEXTO_SUAVE);
        } else if (miTurno) {
            etiquetaEstado.mostrar("TU TURNO", VERDE);
            lblInstruccion.setText("Haz clic en una casilla del tablero enemigo para disparar.");
            lblInstruccion.setForeground(Estilos.TEXTO);
        } else {
            etiquetaEstado.mostrar("TURNO DE " + oponente.getNombre(), ROJO);
            lblInstruccion.setText("Esperando el disparo de " + oponente.getNombre() + "...");
            lblInstruccion.setForeground(Estilos.TEXTO_SUAVE);
        }
    }

    private void mostrarDisparo(Jugador oponente) {
        Jugador tirador = modelo.obtenerTirador();
        Coordenadas coord = modelo.obtenerCoordenadaDisparo();
        if (tirador == null) {
            return;
        }
        boolean yoDispare = tirador == jugador;
        if (modelo.hayTiempoAgotado()) {
            if (yoDispare) {
                ponerMensaje("Se acabo tu tiempo. El turno pasa a " + oponente.getNombre() + ".", Estilos.TEXTO);
            } else {
                ponerMensaje("A " + oponente.getNombre() + " se le acabo el tiempo. Es tu turno.", Estilos.TEXTO);
            }
            return;
        }
        ResultadoDisparo resultado = modelo.obtenerResultadoDisparo();
        if (resultado == null || coord == null) {
            return;
        }
        String casilla = nombreCasilla(coord);
        if (resultado == ResultadoDisparo.AGUA) {
            if (yoDispare) {
                ponerMensaje("Agua en " + casilla + ". El turno pasa a " + oponente.getNombre() + ".", Estilos.TEXTO);
            } else {
                ponerMensaje(oponente.getNombre() + " disparo al agua en " + casilla + ". Es tu turno.", Estilos.TEXTO);
            }
            return;
        }
        String tipo = nombreNave(modelo.obtenerTipoNaveImpactada());
        boolean hundida = modelo.obtenerEstadoNaveImpactada() == EstadoNave.HUNDIDA;
        boolean terminada = modelo.obtenerEstadoPartida() == EstadoPartida.FINALIZADA;
        if (yoDispare) {
            if (terminada) {
                ponerMensaje("Hundiste la ultima nave de " + oponente.getNombre() + ".", ROJO);
            } else if (hundida) {
                ponerMensaje("Impacto en " + casilla + ": hundiste un " + tipo + " de " + oponente.getNombre()
                        + ". Dispara otra vez.", ROJO);
            } else {
                ponerMensaje("Impacto en " + casilla + ": averiaste un " + tipo + " de " + oponente.getNombre()
                        + ". Dispara otra vez.", ROJO);
            }
        } else {
            if (terminada) {
                ponerMensaje(oponente.getNombre() + " hundio tu ultima nave.", AMARILLO);
            } else if (hundida) {
                ponerMensaje("Impacto en " + casilla + ": " + oponente.getNombre() + " hundio tu " + tipo
                        + ". Sigue su turno.", AMARILLO);
            } else {
                ponerMensaje("Impacto en " + casilla + ": " + oponente.getNombre() + " averio tu " + tipo
                        + ". Sigue su turno.", AMARILLO);
            }
        }
    }

    private void mostrarTiempo() {
        if (modelo.obtenerJugadores().size() < 2) {
            return;
        }
        if (modelo.obtenerEstadoPartida() != EstadoPartida.EN_CURSO) {
            lblTiempo.setForeground(Estilos.TEXTO);
            return;
        }
        int segundos = modelo.obtenerTiempoRestante();
        if (segundos <= 10) {
            lblTiempo.setForeground(ROJO);
        } else {
            lblTiempo.setForeground(Estilos.TEXTO);
        }
        if (segundos < 10) {
            lblTiempo.setText("00:0" + segundos);
        } else {
            lblTiempo.setText("00:" + segundos);
        }
    }

    private void mostrarAvisos() {
        if (modelo.hayAbandono()) {
            mostrarAbandono();
            return;
        }
        Jugador tirador = modelo.obtenerTirador();
        if (modelo.hayPosicionInvalida() && tirador == jugador) {
            mostrarAviso("Aviso", "Ya lanzaste un disparo a esta coordenada.");
        } else if (modelo.hayTiempoAgotado() && tirador == jugador) {
            mostrarAviso("Tiempo agotado", "Se acabo el tiempo. Perdiste tu turno.");
        }
        if (modelo.obtenerEstadoPartida() == EstadoPartida.FINALIZADA && !finMostrado) {
            finMostrado = true;
            Jugador oponente = obtenerOponente();
            if (modelo.obtenerGanador() == jugador) {
                mostrarAviso("Victoria", "Hundiste todas las naves de " + oponente.getNombre() + ".");
            } else {
                mostrarAviso("Derrota", oponente.getNombre() + " hundio todas tus naves.");
            }
        }
    }

    private void mostrarAviso(final String titulo, final String mensaje) {
        if (avisoAbierto) {
            return;
        }
        avisoAbierto = true;
        final JFrame ventana = this;
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                VentanaAviso aviso = new VentanaAviso(ventana, titulo, mensaje);
                aviso.setLocationRelativeTo(ventana);
                aviso.mostrar();
                avisoAbierto = false;
            }
        });
    }

    private void ponerMensaje(String texto, Color color) {
        lblMensaje.setForeground(color);
        lblMensaje.setText("<html>" + texto + "</html>");
    }

    private Jugador obtenerOponente() {
        List<Jugador> jugadores = modelo.obtenerJugadores();
        if (jugadores.get(0) == jugador) {
            return jugadores.get(1);
        }
        return jugadores.get(0);
    }

    private String nombreCasilla(Coordenadas coord) {
        return LETRAS.charAt(coord.getX()) + String.valueOf(coord.getY() + 1);
    }

    private String nombreNave(String tipo) {
        if ("PortaAviones".equals(tipo)) {
            return "Porta aviones";
        }
        if (tipo == null) {
            return "barco";
        }
        return tipo;
    }

    private void mostrarAbandono() {
        if (finMostrado || !isVisible()) {
            return;
        }
        finMostrado = true;
        Jugador oponente = obtenerOponente();
        if (jugador.getEstado() == EstadoJugador.ABANDONADO) {
            ponerMensaje("Abandonaste la partida.", Estilos.TEXTO);
            if (modelo.obtenerGanador() != null) {
                mostrarAvisoFinal("Derrota", "Abandonaste la partida. Gana " + oponente.getNombre() + ".");
            } else {
                volverAlMenuDespues();
            }
        } else {
            ponerMensaje(oponente.getNombre() + " salio de la partida.", Estilos.TEXTO);
            mostrarAvisoFinal("Victoria", "Tu rival abandono la partida. Eres el ganador.");
        }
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
