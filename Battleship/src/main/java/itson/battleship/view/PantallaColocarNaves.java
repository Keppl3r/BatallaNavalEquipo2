package itson.battleship.view;

import itson.battleship.controller.IControlador;
import itson.battleship.enums.EstadoJugador;
import itson.battleship.enums.EstadoPartida;
import itson.battleship.enums.MarcaCasilla;
import itson.battleship.enums.OrientacionNave;
import itson.battleship.enums.ResultadoColocacion;
import itson.battleship.model.Coordenadas;
import itson.battleship.model.IModel;
import itson.battleship.model.Jugador;
import itson.battleship.observer.Observador;
import itson.battleship.view.componentes.BotonRedondeado;
import itson.battleship.view.componentes.Estilos;
import itson.battleship.view.componentes.NaveArrastrada;
import itson.battleship.view.componentes.PanelNaves;
import itson.battleship.view.componentes.TableroVista;
import itson.battleship.view.componentes.VentanaAviso;
import itson.battleship.view.componentes.VentanaConfirmacion;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 *          Kevin Adrian Mendoza Moreno - 215752
 *          Luis Francisco Salido Varela - 187523
 *          Jonatan Josue Castelo Peraza - 107624
 */
public class PantallaColocarNaves extends JFrame implements Observador {

    private static final int ANCHO = 819;
    private static final int ALTO = 743;
    private static final Color BOTON_APAGADO = new Color(10, 10, 10);

    private IConectorPeer conectorPeer;
    private IControlador controlador;
    private IModel modelo;
    private Jugador jugador;
    private PantallaPrincipal pantallaPrincipal;
    private boolean juegoIniciado;
    private String tipoArrastrado;
    private boolean vertical;
    private boolean abandonoMostrado;

    private TableroVista tablero;
    private PanelNaves panelNaves;
    private NaveArrastrada naveArrastrada;
    private JLabel lblMensaje;
    private BotonRedondeado btnLimpiar;
    private BotonRedondeado btnLimpiarApagado;
    private BotonRedondeado btnConfirmar;
    private BotonRedondeado btnConfirmarApagado;

    public PantallaColocarNaves(IControlador controlador, IModel modelo, Jugador jugador) {
        this.controlador = controlador;
        this.modelo = modelo;
        this.jugador = jugador;
        this.juegoIniciado = false;
        this.tipoArrastrado = null;
        this.vertical = true;
        this.abandonoMostrado = false;
        initComponents();
        mostrarTablero();
    }

    private void initComponents() {
        setTitle("Battleship - Colocar naves");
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

        JLabel lblTitulo = new JLabel("COLOCA TUS NAVES");
        lblTitulo.setFont(Estilos.fuente(36f));
        lblTitulo.setForeground(Estilos.TEXTO);
        lblTitulo.setBounds(44, 30, 450, 50);
        fondo.add(lblTitulo);

        tablero = new TableroVista(true);
        tablero.setBounds(40, 99, 425, 420);
        fondo.add(tablero);

        panelNaves = new PanelNaves();
        panelNaves.setBounds(483, 89, 304, 444);
        fondo.add(panelNaves);

        lblMensaje = new JLabel(" ");
        lblMensaje.setFont(Estilos.fuente(18f));
        lblMensaje.setBounds(42, 543, 740, 26);
        fondo.add(lblMensaje);

        BotonRedondeado btnAbandonar = new BotonRedondeado("ABANDONAR", Estilos.BOTON_ROJO);
        btnAbandonar.setBounds(44, 658, 231, 60);
        btnAbandonar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hacerClicEnAbandonar();
            }
        });
        fondo.add(btnAbandonar);

        btnLimpiar = new BotonRedondeado("LIMPIAR", Estilos.BOTON_GRIS);
        btnLimpiar.setBounds(317, 658, 208, 60);
        btnLimpiar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hacerClicEnLimpiar();
            }
        });
        fondo.add(btnLimpiar);

        btnLimpiarApagado = new BotonRedondeado("LIMPIAR", BOTON_APAGADO);
        btnLimpiarApagado.setBounds(317, 658, 208, 60);
        fondo.add(btnLimpiarApagado);

        btnConfirmar = new BotonRedondeado("CONFIRMAR", Estilos.BOTON_GRIS);
        btnConfirmar.setBounds(566, 658, 208, 60);
        btnConfirmar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hacerClicEnConfirmar();
            }
        });
        fondo.add(btnConfirmar);

        btnConfirmarApagado = new BotonRedondeado("CONFIRMAR", BOTON_APAGADO);
        btnConfirmarApagado.setBounds(566, 658, 208, 60);
        btnConfirmarApagado.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hacerClicEnConfirmar();
            }
        });
        fondo.add(btnConfirmarApagado);

        naveArrastrada = new NaveArrastrada();
        getLayeredPane().add(naveArrastrada, JLayeredPane.DRAG_LAYER);

        panelNaves.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (SwingUtilities.isRightMouseButton(e)) {
                    girarNave();
                    return;
                }
                String tipo = panelNaves.tipoEn(e.getX(), e.getY());
                if (tipo != null) {
                    arrastrarNave(tipo);
                    moverNaveArrastrada(e);
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (!SwingUtilities.isLeftMouseButton(e) || tipoArrastrado == null) {
                    return;
                }
                Point punto = SwingUtilities.convertPoint(panelNaves, e.getPoint(), tablero);
                Coordenadas coord = tablero.casillaEn(punto.x, punto.y);
                if (coord == null) {
                    regresarNave();
                } else {
                    soltarNave(coord);
                }
            }
        });
        panelNaves.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                moverNaveArrastrada(e);
            }
        });

        MouseAdapter girarConClicDerecho = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (SwingUtilities.isRightMouseButton(e)) {
                    girarNave();
                }
            }
        };
        tablero.addMouseListener(girarConClicDerecho);
        fondo.addMouseListener(girarConClicDerecho);
        pack();
    }

    public void setPantallaPrincipal(PantallaPrincipal pantallaPrincipal) {
        this.pantallaPrincipal = pantallaPrincipal;
    }

    public void iniciar() {
        mostrarTablero();
        setVisible(true);
    }

    public void arrastrarNave(String tipo) {
        if (modelo.tableroConfirmado(jugador)) {
            return;
        }
        if (modelo.obtenerNavesPendientes(jugador, tipo) == 0) {
            mostrarResultado(ResultadoColocacion.TIPO_AGOTADO, tipo);
            return;
        }
        tipoArrastrado = tipo;
        naveArrastrada.mostrar(PanelNaves.longitudDe(tipo), vertical, colorNave());
    }

    public void girarNave() {
        vertical = !vertical;
        if (tipoArrastrado != null) {
            naveArrastrada.girar(vertical);
        }
    }

    public void soltarNave(Coordenadas coord) {
        if (tipoArrastrado == null) {
            return;
        }
        String tipo = tipoArrastrado;
        regresarNave();
        OrientacionNave orientacion = OrientacionNave.HORIZONTAL;
        if (vertical) {
            orientacion = OrientacionNave.VERTICAL;
        }
        ResultadoColocacion resultado = controlador.colocarNave(jugador, tipo, orientacion, coord);
        mostrarResultado(resultado, tipo);
        if (resultado == ResultadoColocacion.NAVE_CERCA) {
            tablero.marcarError(coord);
        }
    }

    public void hacerClicEnLimpiar() {
        if (modelo.tableroConfirmado(jugador)) {
            return;
        }
        controlador.limpiarTablero(jugador);
    }

    public void hacerClicEnConfirmar() {
        if (modelo.tableroConfirmado(jugador)) {
            return;
        }
        if (!modelo.estaFlotaCompleta(jugador)) {
            ponerMensaje("Debes colocar todas las naves para confirmar. Faltan: " + describirFaltantes(), Estilos.ERROR);
            return;
        }
        VentanaAviso aviso = new VentanaAviso(this, "Confirmar tablero",
                "Una vez confirmado, ya no podras modificar tu tablero.", "CONFIRMAR");
        aviso.setLocationRelativeTo(this);
        aviso.mostrar();
        if (aviso.fueAceptada()) {
            hacerClicEnAceptar();
        } else {
            ponerMensaje("Confirmacion cancelada", Estilos.TEXTO_SUAVE);
        }
    }

    public void hacerClicEnAceptar() {
        controlador.confirmarTablero(jugador);
    }

    public void hacerClicEnAbandonar() {
        if (modelo.obtenerEstadoPartida() == EstadoPartida.FINALIZADA) {
            volverAlMenu();
            return;
        }
        VentanaConfirmacion confirmacion = new VentanaConfirmacion(this, "Abandonar partida",
                "Si abandonas, saldras de la partida. Seguro?", "ABANDONAR");
        confirmacion.setLocationRelativeTo(this);
        confirmacion.mostrar();
        if (confirmacion.fueAceptada()) {
            controlador.abandonarPartida(jugador);
        }
    }

    @Override
    public void actualizar() {
        if (juegoIniciado) {
            return;
        }
        if (mostrarAbandono()) {
            return;
        }
        if (modelo.obtenerEstadoPartida() == EstadoPartida.EN_CURSO) {
            juegoIniciado = true;
            mostrarPrincipal();
            return;
        }
        mostrarTablero();
    }

    private void mostrarTablero() {
        boolean[][] ocupadas = modelo.obtenerCasillasOcupadas(jugador);
        MarcaCasilla[][] marcas = new MarcaCasilla[ocupadas.length][ocupadas.length];
        for (int y = 0; y < ocupadas.length; y++) {
            for (int x = 0; x < ocupadas[y].length; x++) {
                if (ocupadas[y][x]) {
                    marcas[y][x] = MarcaCasilla.NAVE;
                } else {
                    marcas[y][x] = MarcaCasilla.VACIA;
                }
            }
        }
        tablero.setColorNave(colorNave());
        tablero.mostrar(marcas, false);

        int[] pendientes = new int[PanelNaves.TIPOS.length];
        for (int i = 0; i < PanelNaves.TIPOS.length; i++) {
            pendientes[i] = modelo.obtenerNavesPendientes(jugador, PanelNaves.TIPOS[i]);
        }
        panelNaves.mostrar(pendientes, colorNave());

        boolean confirmado = modelo.tableroConfirmado(jugador);
        boolean completa = modelo.estaFlotaCompleta(jugador);
        btnLimpiar.setVisible(!confirmado);
        btnLimpiarApagado.setVisible(confirmado);
        btnConfirmar.setVisible(completa);
        btnConfirmarApagado.setVisible(!completa);

        if (confirmado) {
            if (modelo.tablerosConfirmados()) {
                ponerMensaje("Ambos tableros confirmados. Comienza la partida", Estilos.EXITO);
            } else {
                ponerMensaje("Tablero confirmado. Esperando a que tu rival confirme el suyo...", Estilos.EXITO);
            }
        } else if (completa) {
            ponerMensaje("Todas las naves colocadas correctamente. Confirma tu tablero", Estilos.TEXTO_SUAVE);
        } else {
            ponerMensaje("Arrastre una nave al tablero. Click derecho para girarla.", Estilos.TEXTO_SUAVE);
        }
    }

    private void mostrarResultado(ResultadoColocacion resultado, String tipo) {
        switch (resultado) {
            case FUERA_DEL_TABLERO:
                ponerMensaje("La nave no cabe en esa posicion.", Estilos.ERROR);
                break;
            case NAVE_CERCA:
                ponerMensaje("Posicion invalida: la nave no puede quedar pegada a otra.", Estilos.ERROR);
                break;
            case TIPO_AGOTADO:
                ponerMensaje("Ya colocaste todos los " + tipo + " permitidos.", Estilos.ERROR);
                break;
            case TABLERO_CONFIRMADO:
                ponerMensaje("Tu tablero ya esta confirmado.", Estilos.ERROR);
                break;
            default:
                break;
        }
    }

    private void moverNaveArrastrada(MouseEvent e) {
        if (tipoArrastrado == null) {
            return;
        }
        Point punto = SwingUtilities.convertPoint(panelNaves, e.getPoint(), getLayeredPane());
        int mitad = TableroVista.CELDA / 2;
        naveArrastrada.setLocation(punto.x - mitad, punto.y - mitad);
    }

    private void regresarNave() {
        tipoArrastrado = null;
        naveArrastrada.setVisible(false);
    }

    private String describirFaltantes() {
        String texto = "";
        for (String tipo : PanelNaves.TIPOS) {
            int pendientes = modelo.obtenerNavesPendientes(jugador, tipo);
            if (pendientes > 0) {
                texto += pendientes + " " + tipo + " ";
            }
        }
        return texto.trim();
    }

    private Color colorNave() {
        return Estilos.colorDe(jugador.getColor());
    }

    private void ponerMensaje(String texto, Color color) {
        lblMensaje.setForeground(color);
        lblMensaje.setText(texto);
    }

    private void mostrarPrincipal() {
        if (pantallaPrincipal != null) {
            pantallaPrincipal.setLocationRelativeTo(null);
            pantallaPrincipal.iniciar();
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
