package itson.battleship.view;

import itson.battleship.controller.IControlador;
import itson.battleship.model.IModel;
import itson.battleship.model.Jugador;
import itson.battleship.observer.Observador;
import itson.battleship.view.componentes.BotonRedondeado;
import itson.battleship.view.componentes.CampoTexto;
import itson.battleship.view.componentes.Estilos;
import itson.battleship.view.componentes.PanelRedondeado;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 *          Jonatan Josue Castelo Peraza - 107624
 */
public class PantallaUnirsePartida extends JFrame implements Observador {

    private IControlador controlador;
    private IModel modelo;
    private Jugador jugador;
    private IConectorPeer conectorPeer;
    private PantallaPersonalizarFlota pantallaPersonalizar;
    private boolean unido;
    private CampoTexto txtCodigo;
    private JLabel lblError;

    public PantallaUnirsePartida(IControlador controlador, IModel modelo, Jugador jugador) {
        this.controlador = controlador;
        this.modelo = modelo;
        this.jugador = jugador;
        this.unido = false;
        initComponents();
    }

    public void setConectorPeer(IConectorPeer conectorPeer) {
        this.conectorPeer = conectorPeer;
    }

    public void setPantallaPersonalizar(PantallaPersonalizarFlota pantallaPersonalizar) {
        this.pantallaPersonalizar = pantallaPersonalizar;
    }

    private void initComponents() {
        setTitle("Battleship - Unirse a partida");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel fondo = new JPanel();
        fondo.setLayout(null);
        fondo.setBackground(Estilos.FONDO);
        fondo.setPreferredSize(new Dimension(Estilos.ANCHO, Estilos.ALTO));
        setContentPane(fondo);

        JLabel lblTitulo = new JLabel("UNIRSE A PARTIDA");
        lblTitulo.setFont(Estilos.fuente(36f));
        lblTitulo.setForeground(Estilos.TEXTO);
        lblTitulo.setBounds(55, 40, 450, 46);
        fondo.add(lblTitulo);

        PanelRedondeado panel = new PanelRedondeado();
        panel.setBounds(21, 97, 777, 444);

        JLabel lblCodigo = new JLabel("INGRESA EL CODIGO:");
        lblCodigo.setFont(Estilos.fuente(20f));
        lblCodigo.setForeground(Estilos.TEXTO);
        lblCodigo.setBounds(39, 62, 220, 28);
        panel.add(lblCodigo);

        txtCodigo = new CampoTexto();
        txtCodigo.setSugerencia("Codigo de la partida");
        txtCodigo.setBounds(263, 57, 240, 40);
        txtCodigo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hacerClicEnUnirse();
            }
        });
        panel.add(txtCodigo);

        lblError = new JLabel(" ");
        lblError.setFont(Estilos.fuente(16f));
        lblError.setForeground(Estilos.ERROR);
        lblError.setBounds(265, 99, 400, 24);
        panel.add(lblError);

        BotonRedondeado btnRegresar = new BotonRedondeado("REGRESAR", Estilos.BOTON_ROJO);
        btnRegresar.setBounds(50, 359, 213, 57);
        btnRegresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hacerClicEnRegresar();
            }
        });
        panel.add(btnRegresar);

        BotonRedondeado btnUnirse = new BotonRedondeado("UNIRSE", Estilos.BOTON_GRIS);
        btnUnirse.setBounds(512, 345, 231, 60);
        btnUnirse.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hacerClicEnUnirse();
            }
        });
        panel.add(btnUnirse);

        fondo.add(panel);
        pack();
    }

    public void iniciar() {
        setVisible(true);
    }

    public void hacerClicEnUnirse() {
        controlador.unirsePartida(jugador, txtCodigo.getText());
    }

    public void hacerClicEnRegresar() {
        conectorPeer.volverAlMenu();
    }

    @Override
    public void actualizar() {
        if (unido || !isVisible()) {
            return;
        }
        if (modelo.hayCodigoInvalido()) {
            mostrarError("No existe una partida con ese codigo.");
            return;
        }
        if (modelo.hayPartidaLlena()) {
            mostrarError("Esa partida ya esta llena.");
            return;
        }
        if (modelo.obtenerJugadores().contains(jugador)) {
            unido = true;
            mostrarPersonalizarFlota();
        }
    }

    private void mostrarError(String mensaje) {
        txtCodigo.setError(true);
        lblError.setText(mensaje);
    }

    private void mostrarPersonalizarFlota() {
        if (pantallaPersonalizar != null) {
            pantallaPersonalizar.setLocation(getLocation());
            pantallaPersonalizar.iniciar();
        }
        setVisible(false);
    }
}
