package itson.battleship.view;

import itson.battleship.controller.IControlador;
import itson.battleship.model.IModel;
import itson.battleship.model.Jugador;
import itson.battleship.observer.Observador;
import itson.battleship.view.componentes.BotonRedondeado;
import itson.battleship.view.componentes.Estilos;
import itson.battleship.view.componentes.PanelRedondeado;
import itson.battleship.view.componentes.VentanaConfirmacion;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 *          Jonatan Josue Castelo Peraza - 107624
 */
public class PantallaMenu extends JFrame implements Observador {

    private IControlador controlador;
    private IModel modelo;
    private Jugador jugador;
    private IConectorPeer conectorPeer;
    private PantallaUnirsePartida pantallaUnirse;
    private PantallaPersonalizarFlota pantallaPersonalizar;
    private boolean esperandoPartida;

    public PantallaMenu(IControlador controlador, IModel modelo, Jugador jugador) {
        this.controlador = controlador;
        this.modelo = modelo;
        this.jugador = jugador;
        this.esperandoPartida = false;
        initComponents();
    }

    public void setConectorPeer(IConectorPeer conectorPeer) {
        this.conectorPeer = conectorPeer;
    }

    public void setPantallaUnirse(PantallaUnirsePartida pantallaUnirse) {
        this.pantallaUnirse = pantallaUnirse;
    }

    public void setPantallaPersonalizar(PantallaPersonalizarFlota pantallaPersonalizar) {
        this.pantallaPersonalizar = pantallaPersonalizar;
    }

    private void initComponents() {
        setTitle("Battleship - Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel fondo = new JPanel();
        fondo.setLayout(null);
        fondo.setBackground(Estilos.FONDO);
        fondo.setPreferredSize(new Dimension(Estilos.ANCHO, Estilos.ALTO));
        setContentPane(fondo);

        JLabel lblTitulo = new JLabel("BATTLESHIP");
        lblTitulo.setFont(Estilos.fuente(36f));
        lblTitulo.setForeground(Estilos.TEXTO);
        lblTitulo.setBounds(55, 40, 300, 46);
        fondo.add(lblTitulo);

        PanelRedondeado panel = new PanelRedondeado();
        panel.setBounds(206, 196, 407, 345);

        BotonRedondeado btnCrear = new BotonRedondeado("CREAR PARTIDA", Estilos.BOTON_GRIS);
        btnCrear.setBounds(25, 24, 352, 60);
        btnCrear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hacerClicEnCrearPartida();
            }
        });
        panel.add(btnCrear);

        BotonRedondeado btnUnirse = new BotonRedondeado("UNIRSE A PARTIDA", Estilos.BOTON_GRIS);
        btnUnirse.setBounds(25, 117, 352, 60);
        btnUnirse.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hacerClicEnUnirsePartida();
            }
        });
        panel.add(btnUnirse);

        BotonRedondeado btnSalir = new BotonRedondeado("SALIR", Estilos.BOTON_ROJO);
        btnSalir.setBounds(25, 241, 352, 60);
        btnSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hacerClicEnSalir();
            }
        });
        panel.add(btnSalir);

        fondo.add(panel);
        pack();
    }

    public void iniciar() {
        setVisible(true);
    }

    public void hacerClicEnCrearPartida() {
        VentanaConfirmacion confirmacion = new VentanaConfirmacion(this, "Crear partida",
                "Se creara una partida nueva. Deseas continuar?", "CREAR", false);
        confirmacion.setLocationRelativeTo(this);
        confirmacion.mostrar();
        if (confirmacion.fueAceptada()) {
            hacerClicEnConfirmar();
        }
    }

    public void hacerClicEnConfirmar() {
        esperandoPartida = true;
        controlador.crearPartida(jugador);
        conectorPeer.esperarRival();
    }

    public void hacerClicEnUnirsePartida() {
        String ip = JOptionPane.showInputDialog(this,
                "Ingresa la IP del host:\n(Deja 127.0.0.1 si el host esta en esta computadora)", "127.0.0.1");
        if (ip == null || ip.trim().isEmpty()) {
            return;
        }
        if (!conectorPeer.conectarConHost(ip.trim())) {
            JOptionPane.showMessageDialog(this, "No se pudo conectar con el host.\n\nRevisa que:\n"
                    + "1. El host ya haya creado la partida\n2. La IP sea correcta: " + ip.trim()
                    + "\n3. Esten en la misma red", "Error de conexion", JOptionPane.ERROR_MESSAGE);
            return;
        }
        mostrarUnirsePartida();
    }

    public void hacerClicEnSalir() {
        dispose();
        System.exit(0);
    }

    @Override
    public void actualizar() {
        if (!esperandoPartida) {
            return;
        }
        if (modelo.obtenerJugadores().contains(jugador)) {
            esperandoPartida = false;
            mostrarPersonalizarFlota();
        }
    }

    private void mostrarUnirsePartida() {
        if (pantallaUnirse != null) {
            pantallaUnirse.setLocation(getLocation());
            pantallaUnirse.iniciar();
        }
        setVisible(false);
    }

    private void mostrarPersonalizarFlota() {
        if (pantallaPersonalizar != null) {
            pantallaPersonalizar.setLocation(getLocation());
            pantallaPersonalizar.iniciar();
        }
        setVisible(false);
    }
}
