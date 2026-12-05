package itson.battleship.view;

import itson.battleship.controller.IControlador;
import itson.battleship.model.IModel;
import itson.battleship.model.Jugador;
import itson.battleship.observer.Observador;
import itson.battleship.view.componentes.BotonRedondeado;
import itson.battleship.view.componentes.Estilos;
import itson.battleship.view.componentes.PanelRedondeado;
import itson.battleship.view.componentes.VentanaEmergente;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 *
 * @author
 */
public class PantallaMenu extends JFrame implements Observador {

    private IControlador controlador;
    private IModel modelo;
    private Jugador jugador;
    private PantallaUnirsePartida pantallaUnirse;
    private PantallaPersonalizarFlota pantallaPersonalizar;
    private IConectorPeer conectorPeer;
    private boolean esperandoPartida;

    public PantallaMenu(IControlador controlador, IModel modelo, Jugador jugador) {
        this.controlador = controlador;
        this.modelo = modelo;
        this.jugador = jugador;
        this.esperandoPartida = false;
        initComponents();
    }

    public void setPantallaUnirse(PantallaUnirsePartida pantallaUnirse) {
        this.pantallaUnirse = pantallaUnirse;
    }

    public void setPantallaPersonalizar(PantallaPersonalizarFlota pantallaPersonalizar) {
        this.pantallaPersonalizar = pantallaPersonalizar;
    }

    public void setConectorPeer(IConectorPeer conectorPeer) {
        this.conectorPeer = conectorPeer;
    }

    private void initComponents() {
        setTitle("Battleship");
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
        panel.setBounds(206, 213, 407, 345);

        BotonRedondeado btnCrear = new BotonRedondeado("CREAR PARTIDA", Estilos.BOTON_GRIS);
        btnCrear.setBounds(25, 24, 352, 66);
        btnCrear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hacerClicEnCrearPartida();
            }
        });
        panel.add(btnCrear);

        BotonRedondeado btnUnirse = new BotonRedondeado("UNIRSE A PARTIDA", Estilos.BOTON_GRIS);
        btnUnirse.setBounds(25, 126, 352, 66);
        btnUnirse.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hacerClicEnUnirsePartida();
            }
        });
        panel.add(btnUnirse);

        BotonRedondeado btnSalir = new BotonRedondeado("SALIR", Estilos.BOTON_ROJO);
        btnSalir.setBounds(25, 261, 352, 66);
        btnSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        panel.add(btnSalir);

        fondo.add(panel);
        pack();
    }

    public void hacerClicEnCrearPartida() {
        mostrarConfirmacion();
    }

    public void hacerClicEnConfirmar() {
        esperandoPartida = true;
        controlador.crearPartida(jugador);
    }

    public void hacerClicEnUnirsePartida() {
        if (pantallaUnirse == null) {
            String ip = JOptionPane.showInputDialog(this,
                    "Ingresa la IP del host:\n(Deja 127.0.0.1 si el host esta en esta computadora)", "127.0.0.1");
            if (ip == null || ip.trim().isEmpty()) {
                return;
            }
            if (!conectorPeer.conectarConHost(ip.trim())) {
                JOptionPane.showMessageDialog(this,
                        "No se pudo conectar con el host.\n\nRevisa que:\n1. El host ya haya creado la partida\n"
                        + "2. La IP sea correcta: " + ip.trim() + "\n3. Esten en la misma red",
                        "Error de conexion", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }
        mostrarUnirsePartida();
    }

    @Override
    public void actualizar() {
        if (!esperandoPartida) {
            return;
        }
        List<Jugador> jugadores = modelo.obtenerJugadores();
        if (jugadores.contains(jugador)) {
            esperandoPartida = false;
            mostrarPersonalizarFlota();
        }
    }

    private void mostrarConfirmacion() {
        VentanaEmergente confirmacion = new VentanaEmergente(this, "Crear partida",
                "Se creara una partida nueva. Deseas continuar?", "CREAR", "CANCELAR");
        if (confirmacion.mostrar()) {
            hacerClicEnConfirmar();
        }
    }

    private void mostrarUnirsePartida() {
        pantallaUnirse.setLocation(getLocation());
        pantallaUnirse.setVisible(true);
        setVisible(false);
    }

    private void mostrarPersonalizarFlota() {
        pantallaPersonalizar.setLocation(getLocation());
        pantallaPersonalizar.setVisible(true);
        setVisible(false);
    }
}
