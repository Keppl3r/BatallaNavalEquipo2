package itson.battleship.view;

import itson.battleship.controller.IControlador;
import itson.battleship.enums.ColorJugador;
import itson.battleship.enums.EstadoJugador;
import itson.battleship.model.IModel;
import itson.battleship.model.Jugador;
import itson.battleship.observer.Observador;
import itson.battleship.view.componentes.BotonColor;
import itson.battleship.view.componentes.BotonRedondeado;
import itson.battleship.view.componentes.CampoTexto;
import itson.battleship.view.componentes.Estilos;
import itson.battleship.view.componentes.PanelRedondeado;
import itson.battleship.view.componentes.VentanaAviso;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 *          David Duarte - 228615
 *          Luis Francisco Salido Varela - 187523
 *          Jonatan Josue Castelo Peraza - 107624
 */
public class PantallaPersonalizarFlota extends JFrame implements Observador {

    private static final int[] X_COLORES = {277, 358, 439, 520};

    private IConectorPeer conectorPeer;
    private IControlador controlador;
    private IModel modelo;
    private Jugador jugador;
    private PantallaLobby pantallaLobby;
    private boolean enLobby;
    private boolean abandonoMostrado;
    private String ip;

    private JLabel lblCodigo;
    private CampoTexto campoNombre;
    private JLabel lblErrorNombre;
    private JLabel lblErrorColor;
    private BotonColor[] botonesColor;

    public PantallaPersonalizarFlota(IControlador controlador, IModel modelo, Jugador jugador) {
        this.controlador = controlador;
        this.modelo = modelo;
        this.jugador = jugador;
        this.enLobby = false;
        this.abandonoMostrado = false;
        initComponents();
    }

    private void initComponents() {
        setTitle("Battleship - Personalizar flota");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                hacerClicEnRegresar();
            }
        });
        setResizable(false);

        JPanel fondo = new JPanel();
        fondo.setLayout(null);
        fondo.setBackground(Estilos.FONDO);
        fondo.setPreferredSize(new Dimension(Estilos.ANCHO, Estilos.ALTO));
        setContentPane(fondo);

        JLabel lblTitulo = new JLabel("PERSONALIZAR FLOTA");
        lblTitulo.setFont(Estilos.fuente(36f));
        lblTitulo.setForeground(Estilos.TEXTO);
        lblTitulo.setBounds(55, 40, 450, 46);
        fondo.add(lblTitulo);

        lblCodigo = new JLabel(" ");
        lblCodigo.setFont(Estilos.fuente(18f));
        lblCodigo.setForeground(Estilos.TEXTO_SUAVE);
        lblCodigo.setBounds(380, 50, 400, 30);
        lblCodigo.setBorder(new EmptyBorder(0, 0, 0, 8));
        lblCodigo.setHorizontalAlignment(JLabel.RIGHT);
        fondo.add(lblCodigo);

        JLabel lblNombre = new JLabel("INGRESA TU NOMBRE:");
        lblNombre.setFont(Estilos.fuente(20f));
        lblNombre.setForeground(Estilos.TEXTO);
        lblNombre.setBounds(60, 160, 220, 30);
        fondo.add(lblNombre);

        campoNombre = new CampoTexto();
        campoNombre.setSugerencia("Tu nombre");
        campoNombre.setBounds(284, 154, 381, 40);
        campoNombre.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hacerClicEnContinuar();
            }
        });
        fondo.add(campoNombre);

        lblErrorNombre = new JLabel(" ");
        lblErrorNombre.setFont(Estilos.fuente(16f));
        lblErrorNombre.setForeground(Estilos.ERROR);
        lblErrorNombre.setBounds(286, 196, 400, 22);
        fondo.add(lblErrorNombre);

        JLabel lblColor = new JLabel("ELIGE TU COLOR:");
        lblColor.setFont(Estilos.fuente(20f));
        lblColor.setForeground(Estilos.TEXTO);
        lblColor.setBounds(63, 238, 200, 30);
        fondo.add(lblColor);

        ColorJugador[] colores = ColorJugador.values();
        botonesColor = new BotonColor[colores.length];
        for (int i = 0; i < colores.length; i++) {
            final ColorJugador color = colores[i];
            botonesColor[i] = new BotonColor(color);
            botonesColor[i].setBounds(X_COLORES[i], 224, 60, 57);
            botonesColor[i].addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    hacerClicEnColor(color);
                }
            });
            fondo.add(botonesColor[i]);
        }

        lblErrorColor = new JLabel(" ");
        lblErrorColor.setFont(Estilos.fuente(16f));
        lblErrorColor.setForeground(Estilos.ERROR);
        lblErrorColor.setBounds(279, 286, 400, 22);
        fondo.add(lblErrorColor);

        BotonRedondeado btnRegresar = new BotonRedondeado("REGRESAR", Estilos.BOTON_ROJO);
        btnRegresar.setBounds(71, 456, 213, 57);
        btnRegresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hacerClicEnRegresar();
            }
        });
        fondo.add(btnRegresar);

        BotonRedondeado btnContinuar = new BotonRedondeado("CONTINUAR", Estilos.BOTON_GRIS);
        btnContinuar.setBounds(533, 450, 231, 60);
        btnContinuar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hacerClicEnContinuar();
            }
        });
        fondo.add(btnContinuar);

        PanelRedondeado panel = new PanelRedondeado();
        panel.setBounds(21, 97, 777, 444);
        fondo.add(panel);
        pack();
    }

    public void setPantallaLobby(PantallaLobby pantallaLobby) {
        this.pantallaLobby = pantallaLobby;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public void iniciar() {
        mostrarPerfil();
        setVisible(true);
    }

    public void hacerClicEnColor(ColorJugador color) {
        controlador.seleccionarColor(jugador, color);
    }

    public void hacerClicEnContinuar() {
        controlador.cambiarNombre(jugador, campoNombre.getText());
        if (!modelo.haElegidoColor(jugador)) {
            controlador.seleccionarColor(jugador, null);
        }
        controlador.confirmarPerfil(jugador);
    }

    public void hacerClicEnRegresar() {
        controlador.abandonarPartida(jugador);
        volverAlMenu();
    }

    @Override
    public void actualizar() {
        if (enLobby) {
            return;
        }
        if (mostrarAbandono()) {
            return;
        }
        if (modelo.perfilConfirmado(jugador)) {
            enLobby = true;
            mostrarLobby();
            return;
        }
        mostrarPerfil();
    }

    private void mostrarPerfil() {
        if (ip != null) {
            lblCodigo.setText("IP: " + ip + "   CODIGO: " + modelo.obtenerCodigo());
        } else {
            lblCodigo.setText("CODIGO: " + modelo.obtenerCodigo());
        }

        boolean nombreInvalido = modelo.hayNombreInvalido(jugador);
        campoNombre.setError(nombreInvalido);
        if (nombreInvalido) {
            lblErrorNombre.setText("Escribe tu nombre para continuar.");
        } else {
            lblErrorNombre.setText(" ");
        }

        for (BotonColor boton : botonesColor) {
            boolean elegido = modelo.haElegidoColor(jugador) && jugador.getColor() == boton.getColor();
            boton.setSeleccionado(elegido);
        }
        if (modelo.hayColorInvalido(jugador)) {
            lblErrorColor.setText("Elige un color para continuar.");
        } else {
            lblErrorColor.setText(" ");
        }
    }

    private void mostrarLobby() {
        if (pantallaLobby != null) {
            pantallaLobby.setLocation(getLocation());
            pantallaLobby.iniciar();
        }
        setVisible(false);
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
