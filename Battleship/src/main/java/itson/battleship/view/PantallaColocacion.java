/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itson.battleship.view;

import itson.battleship.controller.IControlador;
import itson.battleship.enums.EstadoPartida;
import itson.battleship.enums.OrientacionNave;
import itson.battleship.enums.ResultadoColocacion;
import itson.battleship.model.Coordenadas;
import itson.battleship.model.IModel;
import itson.battleship.model.Jugador;
import itson.battleship.observer.Observador;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/**
 * Pantalla para colocar las naves
 *
 * @author Kevin Adrian Mendoza Moreno
 */
public class PantallaColocacion implements Observador {

    private static final String[] TIPOS = {"PortaAviones", "Crucero", "Submarino", "Barco"};

    private IControlador controlador;
    private IModel modelo;
    private Jugador jugador;

    private JFrame frame;

    // tablero
    private JButton[][] casillas;

    // naves disponibles
    private JButton[] botonesNave;
    private JLabel lblOrientacion;
    private String tipoSeleccionado;
    private OrientacionNave orientacion;

    // mensajes y botones
    private JLabel lblMensaje;
    private JButton btnLimpiar;
    private JButton btnConfirmar;

    private PantallaPrincipal pantallaPrincipal;
    private boolean juegoIniciado;

    public PantallaColocacion(IControlador controlador, IModel modelo, Jugador jugador) {
        this.controlador = controlador;
        this.modelo = modelo;
        this.jugador = jugador;
        this.orientacion = OrientacionNave.HORIZONTAL;
        this.juegoIniciado = false;
    }

    public void setPantallaPrincipal(PantallaPrincipal pantallaPrincipal) {
        this.pantallaPrincipal = pantallaPrincipal;
    }

    public void iniciar() {
        frame = new JFrame("Coloca tus naves - " + jugador.getNombre());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // tablero
        JPanel panelTablero = new JPanel(new GridLayout(11, 11));
        panelTablero.setBorder(BorderFactory.createTitledBorder("Tu tablero"));
        panelTablero.add(new JLabel(""));
        for (int x = 0; x < 10; x++) {
            panelTablero.add(new JLabel(String.valueOf((char) ('A' + x)), SwingConstants.CENTER));
        }
        casillas = new JButton[10][10];
        for (int y = 0; y < 10; y++) {
            panelTablero.add(new JLabel(String.valueOf(y + 1), SwingConstants.CENTER));
            for (int x = 0; x < 10; x++) {
                casillas[y][x] = new JButton();
                casillas[y][x].addActionListener(new CasillaListener(x, y));
                casillas[y][x].addMouseListener(new GirarListener());
                panelTablero.add(casillas[y][x]);
            }
        }

        // naves disponibles
        JPanel panelNaves = new JPanel();
        panelNaves.setLayout(new BoxLayout(panelNaves, BoxLayout.Y_AXIS));
        panelNaves.setBorder(BorderFactory.createTitledBorder("Naves disponibles"));
        botonesNave = new JButton[TIPOS.length];
        for (int i = 0; i < TIPOS.length; i++) {
            botonesNave[i] = new JButton(TIPOS[i]);
            botonesNave[i].addActionListener(new NaveListener(TIPOS[i]));
            panelNaves.add(botonesNave[i]);
        }
        lblOrientacion = new JLabel("Orientacion: horizontal");
        panelNaves.add(lblOrientacion);
        panelNaves.add(new JLabel("Clic derecho para girarla"));

        // mensajes y botones
        lblMensaje = new JLabel(" ");
        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.addActionListener(new LimpiarListener());
        btnConfirmar = new JButton("Confirmar");
        btnConfirmar.addActionListener(new ConfirmarListener());

        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelInferior.add(btnLimpiar);
        panelInferior.add(btnConfirmar);
        panelInferior.add(lblMensaje);

        frame.getContentPane().add(BorderLayout.NORTH, new JLabel(" Elige una nave y da clic en la casilla donde empieza"));
        frame.getContentPane().add(BorderLayout.CENTER, panelTablero);
        frame.getContentPane().add(BorderLayout.EAST, panelNaves);
        frame.getContentPane().add(BorderLayout.SOUTH, panelInferior);

        mostrarTablero();

        frame.setSize(800, 560);
        frame.setLocationByPlatform(true);
        frame.setVisible(true);
    }

    // eventos
    public void hacerClicEnNave(String tipo) {
        tipoSeleccionado = tipo;
        ponerMensaje("Nave elegida: " + tipo);
    }

    public void hacerClicEnCasilla(Coordenadas coord) {
        if (tipoSeleccionado == null) {
            ponerMensaje("Primero elige una nave");
            return;
        }
        ResultadoColocacion resultado = controlador.colocarNave(jugador, tipoSeleccionado, orientacion, coord);
        mostrarResultado(resultado, tipoSeleccionado);
        if (resultado == ResultadoColocacion.NAVE_CERCA) {
            casillas[coord.getY()][coord.getX()].setBackground(Color.RED);
        }
    }

    public void hacerClicEnLimpiar() {
        controlador.limpiarTablero(jugador);
    }

    public void hacerClicEnConfirmar() {
        if (!modelo.estaFlotaCompleta(jugador)) {
            ponerMensaje("Debes colocar todas las naves para confirmar. Faltan: " + describirFaltantes());
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(frame, "Una vez confirmado, ya no podras modificar tu tablero",
                "Confirmar tablero", JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION) {
            hacerClicEnAceptar();
        } else {
            ponerMensaje("Confirmacion cancelada");
        }
    }

    public void hacerClicEnAceptar() {
        controlador.confirmarTablero(jugador);
    }

    // observer
    @Override
    public void actualizar() {
        if (frame == null || juegoIniciado) {
            return;
        }
        if (modelo.obtenerEstadoPartida() == EstadoPartida.EN_CURSO) {
            juegoIniciado = true;
            mostrarPrincipal();
            return;
        }
        boolean listo = modelo.tableroConfirmado(jugador);
        mostrarTablero();

        if (!listo) {
            return;
        }

        btnLimpiar.setEnabled(false);
        btnConfirmar.setEnabled(false);
        if (modelo.tablerosConfirmados()) {
            ponerMensaje("Ambos tableros confirmados. Comienza la partida");
        } else {
            ponerMensaje("Tablero confirmado. Esperando a que tu rival confirme el suyo...");
        }
    }

    private void mostrarPrincipal() {
        if (pantallaPrincipal != null) {
            pantallaPrincipal.setLocationRelativeTo(null);
            pantallaPrincipal.iniciar();
        }
        frame.setVisible(false);
    }

    private void mostrarTablero() {
        boolean[][] ocupadas = modelo.obtenerCasillasOcupadas(jugador);
        for (int y = 0; y < ocupadas.length; y++) {
            for (int x = 0; x < ocupadas[y].length; x++) {
                if (ocupadas[y][x]) {
                    casillas[y][x].setBackground(Color.DARK_GRAY);
                } else {
                    casillas[y][x].setBackground(new Color(173, 216, 230));
                }
            }
        }

        for (int i = 0; i < TIPOS.length; i++) {
            int pendientes = modelo.obtenerNavesPendientes(jugador, TIPOS[i]);
            botonesNave[i].setText(TIPOS[i] + " x" + pendientes);
            botonesNave[i].setEnabled(pendientes > 0);
        }

        boolean completa = modelo.estaFlotaCompleta(jugador);
        btnConfirmar.setEnabled(completa);
        if (completa) {
            ponerMensaje("Todas las naves colocadas correctamente. Confirma tu tablero");
        } else {
            ponerMensaje("Debes colocar todas las naves para confirmar. Faltan: " + describirFaltantes());
        }
    }

    private void mostrarResultado(ResultadoColocacion resultado, String tipo) {
        switch (resultado) {
            case FUERA_DEL_TABLERO:
                ponerMensaje("La nave no cabe en esa posicion");
                break;
            case NAVE_CERCA:
                ponerMensaje("Posicion invalida: la nave no puede quedar pegada a otra");
                break;
            case TIPO_AGOTADO:
                ponerMensaje("Ya colocaste todos los " + tipo + " permitidos");
                break;
            case TABLERO_CONFIRMADO:
                ponerMensaje("Tu tablero ya esta confirmado");
                break;
        }
    }

    private String describirFaltantes() {
        String texto = "";
        for (String tipo : TIPOS) {
            int pendientes = modelo.obtenerNavesPendientes(jugador, tipo);
            if (pendientes > 0) {
                texto += pendientes + " " + tipo + " ";
            }
        }
        return texto.trim();
    }

    private void ponerMensaje(String mensaje) {
        lblMensaje.setText(mensaje);
    }


    private void girar() {
        if (orientacion == OrientacionNave.HORIZONTAL) {
            orientacion = OrientacionNave.VERTICAL;
            lblOrientacion.setText("Orientacion: vertical");
        } else {
            orientacion = OrientacionNave.HORIZONTAL;
            lblOrientacion.setText("Orientacion: horizontal");
        }
    }

    // listeners
    class CasillaListener implements ActionListener {

        private int x;
        private int y;

        public CasillaListener(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void actionPerformed(ActionEvent event) {
            hacerClicEnCasilla(new Coordenadas(x, y));
        }
    }

    class GirarListener extends MouseAdapter {

        public void mousePressed(MouseEvent event) {
            if (SwingUtilities.isRightMouseButton(event)) {
                girar();
            }
        }
    }

    class NaveListener implements ActionListener {

        private String tipo;

        public NaveListener(String tipo) {
            this.tipo = tipo;
        }

        public void actionPerformed(ActionEvent event) {
            hacerClicEnNave(tipo);
        }
    }

    class LimpiarListener implements ActionListener {

        public void actionPerformed(ActionEvent event) {
            hacerClicEnLimpiar();
        }
    }

    class ConfirmarListener implements ActionListener {

        public void actionPerformed(ActionEvent event) {
            hacerClicEnConfirmar();
        }
    }

}
